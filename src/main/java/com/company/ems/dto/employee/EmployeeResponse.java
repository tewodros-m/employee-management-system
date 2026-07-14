package com.company.ems.dto.employee;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import com.company.ems.enums.EmployeeStatus;
import com.company.ems.enums.Gender;

public record EmployeeResponse(

        UUID id,

        String employeeNumber,

        String firstName,

        String lastName,

        String email,

        String phone,

        Gender gender,

        LocalDate dateOfBirth,

        LocalDate hireDate,

        EmployeeStatus status,

        BigDecimal salary,

        String departmentName,

        String positionTitle,

        String managerName,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

) {
}
