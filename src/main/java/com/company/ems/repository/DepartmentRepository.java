package com.company.ems.repository;

import java.util.Optional;
import java.util.UUID;

import com.company.ems.entity.Department;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DepartmentRepository
        implements PanacheRepositoryBase<Department, UUID> {

    public Optional<Department> findByName(String name) {

        return find("name", name)
                .firstResultOptional();

    }

}