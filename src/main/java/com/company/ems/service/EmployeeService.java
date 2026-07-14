package com.company.ems.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.company.ems.dto.common.ApiResponse;
import com.company.ems.dto.common.PageResponse;
import com.company.ems.dto.employee.CreateEmployeeRequest;
import com.company.ems.dto.employee.EmployeeResponse;
import com.company.ems.dto.employee.UpdateEmployeeRequest;
import com.company.ems.entity.Department;
import com.company.ems.entity.Employee;
import com.company.ems.entity.Position;
import com.company.ems.enums.EmployeeStatus;
import com.company.ems.exception.ConflictException;
import com.company.ems.mapper.EmployeeMapper;
import com.company.ems.repository.DepartmentRepository;
import com.company.ems.repository.EmployeeRepository;
import com.company.ems.repository.PositionRepository;

import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.panache.common.Page;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class EmployeeService {

        private final EmployeeRepository employeeRepository;
        private final DepartmentRepository departmentRepository;
        private final PositionRepository positionRepository;
        private final EmployeeMapper employeeMapper;

        @Inject
        public EmployeeService(
                        EmployeeRepository employeeRepository,
                        DepartmentRepository departmentRepository,
                        PositionRepository positionRepository,
                        EmployeeMapper employeeMapper) {
                this.employeeRepository = employeeRepository;
                this.departmentRepository = departmentRepository;
                this.positionRepository = positionRepository;
                this.employeeMapper = employeeMapper;
        }

        @Transactional
        public ApiResponse<EmployeeResponse> create(CreateEmployeeRequest request) {

                String email = request.email() == null ? null : request.email().toLowerCase();
                String employeeNumber = request.employeeNumber().toUpperCase();

                if (employeeRepository.findByEmail(email).isPresent()) {
                        throw new ConflictException(
                                        "Employee with email '%s' already exists".formatted(email));
                }

                if (employeeRepository.findByEmployeeNumber(employeeNumber).isPresent()) {
                        throw new ConflictException(
                                        "Employee with employee number '%s' already exists"
                                                        .formatted(employeeNumber));
                }

                Department department = departmentRepository.getDepartment(request.departmentId());

                Position position = positionRepository.getPosition(request.positionId());

                Employee manager = null;
                if (request.managerId() != null) {
                        manager = employeeRepository.getEmployee(request.managerId());
                }

                Employee employee = new Employee(
                                employeeNumber,
                                request.firstName(),
                                request.lastName(),
                                email,
                                request.phone(),
                                request.gender(),
                                request.dateOfBirth(),
                                request.hireDate(),
                                EmployeeStatus.ACTIVE,
                                request.salary(),
                                department,
                                position,
                                manager);

                employeeRepository.persist(employee);

                return new ApiResponse<>(
                                true,
                                "Employee created successfully",
                                employeeMapper.toResponse(employee),
                                LocalDateTime.now());
        }

        @Transactional
        public ApiResponse<EmployeeResponse> getById(UUID id) {

                Employee employee = employeeRepository.getEmployee(id);

                return new ApiResponse<>(
                                true,
                                "Employee retrieved successfully",
                                employeeMapper.toResponse(employee),
                                LocalDateTime.now());

        }

        @Transactional
        public ApiResponse<PageResponse<EmployeeResponse>> getAll(int page, int size, String search) {

                if (size > 100) {
                        size = 100;
                }

                PanacheQuery<Employee> query = employeeRepository.search(search);

                query.page(Page.of(page, size));

                List<EmployeeResponse> employeeResponses = query.list().stream().map(employeeMapper::toResponse)
                                .toList();

                PageResponse<EmployeeResponse> pageResponse = new PageResponse<>(
                                employeeResponses,
                                page,
                                size,
                                query.count(),
                                query.pageCount(),
                                page == 0,
                                page + 1 >= query.pageCount());

                return new ApiResponse<>(
                                true,
                                "Employees retrieved successfully",
                                pageResponse,
                                LocalDateTime.now());

        }

        @Transactional
        public ApiResponse<EmployeeResponse> update(UUID id, UpdateEmployeeRequest request) {

                Employee employee = employeeRepository.getEmployee(id);
                String email = request.email() == null ? null : request.email().toLowerCase();

                if (email != null) {
                        employeeRepository.findByEmail(email)
                                        .ifPresent(existing -> {
                                                if (!existing.getId().equals(id))
                                                        throw new ConflictException(
                                                                        "Employee with email '%s' already exists"
                                                                                        .formatted(email));
                                        });
                }

                Department department = departmentRepository.getDepartment(request.departmentId());

                Position position = positionRepository.getPosition(request.positionId());

                Employee manager = null;

                if (request.managerId() != null) {
                        if (id == request.managerId()) {
                                throw new ConflictException("Employee cannot be their own manager");
                        }

                        manager = employeeRepository.getEmployee(request.managerId());
                }

                employee.update(
                                request.firstName(),
                                request.lastName(),
                                request.email(),
                                request.phone(),
                                request.gender(),
                                request.dateOfBirth(),
                                request.salary(),
                                department,
                                position,
                                manager);

                return new ApiResponse<>(
                                true,
                                "Employee updated successfully",
                                employeeMapper.toResponse(employee),
                                LocalDateTime.now());
        }

        @Transactional
        public ApiResponse<Void> delete(UUID id) {

                Employee employee = employeeRepository.getEmployee(id);

                if (employee.getStatus() == EmployeeStatus.INACTIVE) {
                        throw new ConflictException("Employee is already inactive");
                }

                employee.deactivate();
                return new ApiResponse<>(
                                true,
                                "Employee deactivated successfully",
                                null,
                                LocalDateTime.now());
        }

        @Transactional
        public ApiResponse<Void> activate(UUID id) {
                Employee employee = employeeRepository.getEmployee(id);

                if (employee.getStatus() == EmployeeStatus.ACTIVE) {
                        throw new ConflictException("Employee is already active");
                }

                employee.activate();
                return new ApiResponse<>(
                                true,
                                "Employee activated successfully",
                                null,
                                LocalDateTime.now());
        }
}
