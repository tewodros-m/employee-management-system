package com.company.ems.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.company.ems.dto.common.ApiResponse;
import com.company.ems.dto.common.PageResponse;
import com.company.ems.dto.department.CreateDepartmentRequest;
import com.company.ems.dto.department.DepartmentResponse;
import com.company.ems.dto.department.UpdateDepartmentRequest;
import com.company.ems.entity.Department;
import com.company.ems.exception.ConflictException;
import com.company.ems.exception.ResourceNotFoundException;
import com.company.ems.mapper.DepartmentMapper;
import com.company.ems.repository.DepartmentRepository;

import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.panache.common.Page;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class DepartmentService {

        private final DepartmentRepository repository;
        private final DepartmentMapper mapper;

        @Inject
        public DepartmentService(DepartmentRepository repository, DepartmentMapper mapper) {
                this.repository = repository;
                this.mapper = mapper;
        }

        @Transactional
        public ApiResponse<DepartmentResponse> create(CreateDepartmentRequest request) {

                if (repository.findByName(request.name()).isPresent()) {
                        throw new ConflictException(
                                        "Department with name '%s' already exists".formatted(request.name()));
                }

                Department department = new Department(request.name(), request.description());
                repository.persist(department);

                return new ApiResponse<>(
                                true,
                                "Department created successfully",
                                mapper.toResponse(department),
                                LocalDateTime.now());
        }

        public ApiResponse<DepartmentResponse> getById(UUID id) {

                Department department = repository
                                .findByIdOptional(id)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Department not found"));

                return new ApiResponse<>(
                                true,
                                "Department retrieved successfully",
                                mapper.toResponse(department),
                                LocalDateTime.now());

        }

        // public ApiResponse<List<DepartmentResponse>> getAll() {

        // List<DepartmentResponse> departments = repository.findAll()
        // .stream()
        // .map(mapper::toResponse)
        // .toList();

        // return new ApiResponse<>(
        // true,
        // "Departments retrieved successfully",
        // departments,
        // LocalDateTime.now());

        // }

        public ApiResponse<PageResponse<DepartmentResponse>> getAll(int page, int size, String search) {
                PanacheQuery<Department> query = repository.search(search);

                query.page(Page.of(page, size));

                List<DepartmentResponse> departments = query.list()
                                .stream()
                                .map(mapper::toResponse)
                                .toList();

                PageResponse<DepartmentResponse> pageResponse = new PageResponse<>(
                                departments,
                                page,
                                size,
                                query.count(),
                                query.pageCount(),
                                page == 0,
                                page + 1 >= query.pageCount());

                return new ApiResponse<>(
                                true,
                                "Departments fetched successfully",
                                pageResponse,
                                LocalDateTime.now()

                );
        }

        @Transactional
        public ApiResponse<DepartmentResponse> update(
                        UUID id,
                        UpdateDepartmentRequest request) {

                Department department = repository
                                .findByIdOptional(id)
                                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

                repository.findByName(request.name())
                                .ifPresent(existing -> {
                                        if (!existing.getId().equals(id)) {
                                                throw new ConflictException(
                                                                "Department with name '%s' already exists"
                                                                                .formatted(request.name()));
                                        }
                                });

                department.update(
                                request.name(),
                                request.description());

                return new ApiResponse<>(
                                true,
                                "Department updated successfully",
                                mapper.toResponse(department),
                                LocalDateTime.now());
        }

        @Transactional
        public ApiResponse<Void> delete(UUID id) {
                Department department = repository.findByIdOptional(id)
                                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

                repository.delete(department);
                return new ApiResponse<>(
                                true,
                                "Department deleted successfully",
                                null,
                                LocalDateTime.now());

        }

}