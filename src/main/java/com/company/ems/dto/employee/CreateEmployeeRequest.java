package com.company.ems.dto.employee;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import com.company.ems.enums.Gender;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CreateEmployeeRequest(

                @NotBlank(message = "Employee number is required") @Size(max = 50, message = "Employee number must be at most 50 characters") String employeeNumber,

                @NotBlank(message = "First name is required") @Size(max = 50, message = "First name must be at most 50 characters") String firstName,

                @NotBlank(message = "Last name is required") @Size(max = 50, message = "Last name must be at most 50 characters") String lastName,

                @Email(message = "Invalid email format") String email,

                @NotBlank(message = "Phone number is required") String phone,

                @NotNull(message = "Gender is required") Gender gender,

                @NotNull(message = "Date of birth is required") @Past(message = "Date of birth must be in the past") LocalDate dateOfBirth,

                @NotNull(message = "Hire date is required") @PastOrPresent(message = "Hire date must be in the past or present") LocalDate hireDate,

                @NotNull(message = "Salary is required") @Positive(message = "Salary must be a positive value") BigDecimal salary,

                @NotNull(message = "Department ID is required") UUID departmentId,

                @NotNull(message = "Position ID is required") UUID positionId,

                UUID managerId

) {

}
