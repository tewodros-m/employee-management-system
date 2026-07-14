package com.company.ems.service;

import java.time.LocalDateTime;

import com.company.ems.dto.common.ApiResponse;
import com.company.ems.dto.employee.CreateEmployeeRequest;
import com.company.ems.dto.employee.EmployeeResponse;
import com.company.ems.entity.Department;
import com.company.ems.entity.Employee;
import com.company.ems.entity.Position;
import com.company.ems.enums.EmployeeStatus;
import com.company.ems.exception.ConflictException;
import com.company.ems.exception.ResourceNotFoundException;
import com.company.ems.mapper.EmployeeMapper;
import com.company.ems.repository.DepartmentRepository;
import com.company.ems.repository.EmployeeRepository;
import com.company.ems.repository.PositionRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class EmployeeService {

        private final EmployeeRepository employeeRepository;
        private final DepartmentRepository departmentRepository;
        private final PositionRepository positionRepository;
        private final EmployeeMapper employeeMapper;

        @Inject
        public EmployeeService(
                        EmployeeRepository employeeRepository,
                        DepartmentRepository departmentRepository,
                        PositionRepository positionRepository,
                        EmployeeMapper employeeMapper) {
                this.employeeRepository = employeeRepository;
                this.departmentRepository = departmentRepository;
                this.positionRepository = positionRepository;
                this.employeeMapper = employeeMapper;
        }

        @Transactional
        public ApiResponse<EmployeeResponse> create(CreateEmployeeRequest request) {

                String email = request.email().toLowerCase();

                if (employeeRepository.findByEmail(email).isPresent()) {
                        throw new ConflictException(
                                        "Employee with email '%s' already exists".formatted(email));
                }

                if (employeeRepository.findByEmployeeNumber(request.employeeNumber()).isPresent()) {
                        throw new ConflictException(
                                        "Employee with employee number '%s' already exists"
                                                        .formatted(request.employeeNumber()));
                }

                Department department = departmentRepository
                                .findByIdOptional(request.departmentId())
                                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

                Position position = positionRepository
                                .findByIdOptional(request.positionId())
                                .orElseThrow(() -> new ResourceNotFoundException("Position not found"));

                Employee manager = null;
                if (request.managerId() != null) {
                        manager = employeeRepository
                                        .findByIdOptional(request.managerId())
                                        .orElseThrow(() -> new ResourceNotFoundException("Manager not found"));
                }

                Employee employee = new Employee(
                                request.employeeNumber().toUpperCase(),
                                request.firstName(),
                                request.lastName(),
                                email,
                                request.phone(),
                                request.gender(),
                                request.dateOfBirth(),
                                request.hireDate(),
                                EmployeeStatus.ACTIVE,
                                request.salary(),
                                department,
                                position,
                                manager);

                employeeRepository.persist(employee);

                return new ApiResponse<>(
                                true,
                                "Employee created successfully",
                                employeeMapper.toResponse(employee),
                                LocalDateTime.now());
        }

}
