package com.company.ems.mapper;

import com.company.ems.dto.employee.EmployeeResponse;
import com.company.ems.entity.Employee;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class EmployeeMapper {

    public EmployeeResponse toResponse(Employee employee) {
        String managerName = null;

        if (employee.getManager() != null) {
            managerName = employee.getManager().getFirstName()
                    + " "
                    + employee.getManager().getLastName();
        }

        return new EmployeeResponse(
                employee.getId(),
                employee.getEmployeeNumber(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail(),
                employee.getPhone(),
                employee.getGender(),
                employee.getDateOfBirth(),
                employee.getHireDate(),
                employee.getStatus(),
                employee.getSalary(),
                employee.getDepartment().getName(),
                employee.getPosition().getTitle(),
                managerName,
                employee.getCreatedAt(),
                employee.getUpdatedAt());
    }
}
