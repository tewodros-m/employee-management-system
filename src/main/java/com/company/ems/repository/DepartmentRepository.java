package com.company.ems.repository;

import java.util.Optional;

import com.company.ems.entity.Department;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DepartmentRepository implements PanacheRepository<Department> {

    public Optional<Department> findByName(String name){

        return find("name", name).firstResultOptional();

    }

}