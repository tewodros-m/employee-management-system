package com.company.ems.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.company.ems.dto.common.ApiResponse;
import com.company.ems.dto.common.PageResponse;
import com.company.ems.dto.position.CreatePositionRequest;
import com.company.ems.dto.position.PositionResponse;
import com.company.ems.dto.position.UpdatePositionRequest;
import com.company.ems.entity.Position;
import com.company.ems.exception.ConflictException;
import com.company.ems.exception.ResourceNotFoundException;
import com.company.ems.mapper.PositionMapper;
import com.company.ems.repository.PositionRepository;

import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.panache.common.Page;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class PositionService {

    private final PositionRepository positionRepository;
    private final PositionMapper positionMapper;

    @Inject
    public PositionService(PositionRepository repository, PositionMapper mapper) {
        this.positionRepository = repository;
        this.positionMapper = mapper;
    }

    @Transactional
    public ApiResponse<PositionResponse> create(CreatePositionRequest request) {

        if (positionRepository.findByTitle(request.title()).isPresent()) {
            throw new ConflictException("Position with title '%s' already exists".formatted(request.title()));
        }

        Position position = new Position(request.title(), request.description());
        positionRepository.persist(position);

        return new ApiResponse<>(
                true,
                "Position created successfully",
                positionMapper.toResponse(position),
                LocalDateTime.now());
    }

    public ApiResponse<PositionResponse> getById(UUID id) {
        Position position = positionRepository
                .findByIdOptional(id)
                .orElseThrow(() -> new ResourceNotFoundException("Position not found"));

        return new ApiResponse<>(
                true,
                "Position retrieved successfully",
                positionMapper.toResponse(position),
                LocalDateTime.now());
    }

    public ApiResponse<PageResponse<PositionResponse>> getAll(int page, int size, String search) {

        PanacheQuery<Position> query = positionRepository.search(search);

        query.page(Page.of(page, size));

        List<PositionResponse> positions = query.list().stream().map(positionMapper::toResponse).toList();

        PageResponse<PositionResponse> pageResponse = new PageResponse<>(
                positions,
                page,
                size,
                query.count(),
                query.pageCount(),
                page == 0,
                page + 1 >= query.pageCount());

        return new ApiResponse<>(
                true,
                "Positions retrieved successfully",
                pageResponse,
                LocalDateTime.now());
    }

    @Transactional
    public ApiResponse<PositionResponse> update(
            UUID id,
            UpdatePositionRequest request) {

        Position position = positionRepository
                .findByIdOptional(id)
                .orElseThrow(() -> new ResourceNotFoundException("Position not found"));

        positionRepository.findByTitle(request.title())
                .ifPresent(existing -> {
                    if (!existing.getId().equals(id)) {
                        throw new ConflictException(
                                "Position with title '%s' already exists".formatted(request.title()));
                    }
                });

        position.update(request.title(), request.description());

        return new ApiResponse<>(
                true,
                "Position updated successfully",
                positionMapper.toResponse(position),
                LocalDateTime.now());
    }

    @Transactional
    public ApiResponse<Void> delete(UUID id) {

        Position position = positionRepository
                .findByIdOptional(id)
                .orElseThrow(() -> new ResourceNotFoundException("Position not found"));

        positionRepository.delete(position);

        return new ApiResponse<>(
                true,
                "Position deleted successfully",
                null,
                LocalDateTime.now());
    }

}
