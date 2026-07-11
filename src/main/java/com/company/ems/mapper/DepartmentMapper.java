package com.company.ems.mapper;

import com.company.ems.dto.department.DepartmentResponse;
import com.company.ems.entity.Department;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DepartmentMapper {

    public DepartmentResponse toResponse(Department department) {
        return new DepartmentResponse(department.getId(), department.getName(), department.getDescription(),
                department.getCreatedAt(), department.getUpdatedAt());
    }

}
