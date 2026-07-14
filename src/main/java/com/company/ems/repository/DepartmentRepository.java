package com.company.ems.repository;

import java.util.Optional;
import java.util.UUID;

import com.company.ems.entity.Department;
import com.company.ems.exception.ResourceNotFoundException;

import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DepartmentRepository
        implements PanacheRepositoryBase<Department, UUID> {

    public Optional<Department> findByName(String name) {

        return find("name", name)
                .firstResultOptional();

    }

    public PanacheQuery<Department> search(String search) {
        if (search == null || search.isBlank()) {
            return findAll();
        }

        return find("LOWER(name) LIKE ?1", "%" + search.trim() + "%");
    }

    public Department getDepartment(UUID id) {
        return findByIdOptional(id).orElseThrow(() -> new ResourceNotFoundException("Department not found"));
    }

}
