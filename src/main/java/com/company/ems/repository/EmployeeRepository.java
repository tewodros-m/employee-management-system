package com.company.ems.repository;

import java.util.Optional;
import java.util.UUID;

import com.company.ems.entity.Employee;
import com.company.ems.enums.EmployeeStatus;
import com.company.ems.exception.ResourceNotFoundException;

import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class EmployeeRepository implements PanacheRepositoryBase<Employee, UUID> {

    public Optional<Employee> findByEmail(String email) {
        return find("LOWER(email) = LOWER(?1)", email).firstResultOptional();
    }

    public Optional<Employee> findByEmployeeNumber(String employeeNumber) {
        return find("employeeNumber", employeeNumber).firstResultOptional();
    }

    public PanacheQuery<Employee> search(String search) {
        if (search == null || search.isBlank()) {
            return find("status", EmployeeStatus.ACTIVE);
        }

        String keyword = "%" + search.trim().toLowerCase() + "%";

        return find("""
                LOWER(firstName) LIKE ?1
                OR LOWER(lastName) LIKE ?1
                OR LOWER(email) LIKE ?1
                OR LOWER(employeeNumber) LIKE ?1
                OR LOWER(phone) LIKE ?1
                """, keyword, EmployeeStatus.ACTIVE);
    }

    public Employee getEmployee(UUID id) {
        return findByIdOptional(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
    }

}
