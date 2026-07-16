package com.company.ems.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.company.ems.dto.attendance.AttendanceResponse;
import com.company.ems.dto.attendance.CheckInRequest;
import com.company.ems.dto.attendance.CheckOutRequest;
import com.company.ems.dto.common.ApiResponse;
import com.company.ems.dto.common.PageResponse;
import com.company.ems.entity.Attendance;
import com.company.ems.entity.Employee;
import com.company.ems.enums.AttendanceStatus;
import com.company.ems.enums.EmployeeStatus;
import com.company.ems.exception.ConflictException;
import com.company.ems.mapper.AttendanceMapper;
import com.company.ems.repository.AttendanceRepository;
import com.company.ems.repository.EmployeeRepository;

import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.panache.common.Page;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class AttendanceService {

        private final AttendanceRepository attendanceRepository;
        private final EmployeeRepository employeeRepository;
        private final AttendanceMapper attendanceMapper;

        @Inject
        public AttendanceService(
                        AttendanceRepository attendanceRepository,
                        EmployeeRepository employeeRepository,
                        AttendanceMapper attendanceMapper) {

                this.attendanceRepository = attendanceRepository;
                this.employeeRepository = employeeRepository;
                this.attendanceMapper = attendanceMapper;
        }

        @Transactional
        public ApiResponse<AttendanceResponse> checkIn(CheckInRequest request) {

                Employee employee = employeeRepository.getEmployee(request.employeeId());

                if (employee.getStatus() != EmployeeStatus.ACTIVE) {
                        throw new ConflictException("Inactive employee can not check in.");
                }

                LocalDate today = LocalDate.now();
                LocalDateTime now = LocalDateTime.now();

                attendanceRepository.findByEmployeeAndDate(request.employeeId(), today)
                                .ifPresent(existing -> {
                                        throw new ConflictException("Employee has already checked in today.");
                                });

                Attendance attendance = new Attendance(
                                employee,
                                today,
                                now);

                attendanceRepository.persist(attendance);

                return new ApiResponse<>(
                                true,
                                "Check-in successful.",
                                attendanceMapper.toResponse(attendance),
                                LocalDateTime.now());

        }

        @Transactional
        public ApiResponse<AttendanceResponse> checkOut(CheckOutRequest request) {

                Employee employee = employeeRepository.getEmployee(request.employeeId());

                Attendance attendance = attendanceRepository
                                .findByEmployeeAndDate(
                                                employee.getId(),
                                                LocalDate.now())
                                .orElseThrow(() -> new ConflictException("Employee has not checked in today."));

                if (attendance.getCheckOut() != null) {
                        throw new ConflictException("Employee has already checked out today.");
                }

                LocalDateTime now = LocalDateTime.now();
                Duration duration = Duration.between(attendance.getCheckIn(), now);
                long seconds = duration.getSeconds();
                BigDecimal workingHours = BigDecimal.valueOf(seconds).divide(BigDecimal.valueOf(3600), 2,
                                RoundingMode.HALF_UP);

                AttendanceStatus status = workingHours.compareTo(BigDecimal.valueOf(8)) >= 0 ? AttendanceStatus.PRESENT
                                : AttendanceStatus.HALF_DAY;

                attendance.checkOut(now, workingHours, status);

                return new ApiResponse<>(
                                true,
                                "Check-out successful.",
                                attendanceMapper.toResponse(attendance),
                                LocalDateTime.now());
        }

        @Transactional
        public ApiResponse<PageResponse<AttendanceResponse>> getEmployeeAttendance(
                        UUID employeeId,
                        int page,
                        int size) {

                employeeRepository.getEmployee(employeeId);

                PanacheQuery<Attendance> query = attendanceRepository
                                .findByEmployee(employeeId);

                query.page(Page.of(page, size));

                List<AttendanceResponse> responses = query.list()
                                .stream()
                                .map(attendanceMapper::toResponse)
                                .toList();

                PageResponse<AttendanceResponse> pageResponse = new PageResponse<>(
                                responses,
                                page,
                                size,
                                query.count(),
                                query.pageCount(),
                                page == 0,
                                page + 1 >= query.pageCount());

                return new ApiResponse<>(
                                true,
                                "Attendance retrieved successfully",
                                pageResponse,
                                LocalDateTime.now());

        }

        @Transactional
        public ApiResponse<PageResponse<AttendanceResponse>> getByDate(
                        LocalDate date,
                        int page,
                        int size) {

                PanacheQuery<Attendance> query = attendanceRepository.findByDate(date);

                query.page(Page.of(page, size));

                List<AttendanceResponse> responses = query.list()
                                .stream()
                                .map(attendanceMapper::toResponse)
                                .toList();

                PageResponse<AttendanceResponse> pageResponse = new PageResponse<>(
                                responses,
                                page,
                                size,
                                query.count(),
                                query.pageCount(),
                                page == 0,
                                page + 1 >= query.pageCount());

                return new ApiResponse<>(
                                true,
                                "Attendance retrieved successfully",
                                pageResponse,
                                LocalDateTime.now());
        }

}
