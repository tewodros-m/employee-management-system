package com.company.ems.mapper;

import com.company.ems.dto.attendance.AttendanceResponse;
import com.company.ems.entity.Attendance;
import com.company.ems.entity.Employee;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AttendanceMapper {

    public AttendanceResponse toResponse(
            Attendance attendance) {

        Employee employee = attendance.getEmployee();

        return new AttendanceResponse(

                attendance.getId(),

                employee.getId(),

                employee.getFirstName()
                        + " "
                        + employee.getLastName(),

                attendance.getDate(),

                attendance.getCheckIn(),

                attendance.getCheckOut(),

                attendance.getWorkingHours(),

                attendance.getStatus(),

                attendance.getCreatedAt(),

                attendance.getUpdatedAt());
    }

}
