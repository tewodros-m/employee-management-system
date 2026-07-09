package com.company.ems.service;

import com.company.ems.dto.department.CreateDepartmentRequest;
import com.company.ems.dto.department.DepartmentResponse;
import com.company.ems.entity.Department;
import com.company.ems.exception.ConflictException;
import com.company.ems.mapper.DepartmentMapper;
import com.company.ems.repository.DepartmentRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class DepartmentService {

    private final DepartmentRepository repository;
    private final DepartmentMapper mapper;

    @Inject
    public DepartmentService(DepartmentRepository repository, DepartmentMapper mapper){ 
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    public DepartmentResponse create(CreateDepartmentRequest request){

        if(repository.findByName(request.name()).isPresent()){
            throw new ConflictException("Department with name '%s' already exists".formatted(request.name()));
        }

        Department department = new Department(request.name(), request.description());
        repository.persist(department);

        return mapper.toResponse(department);
    }

}