package com.company.ems.service;

import com.company.ems.dto.position.CreatePositionRequest;
import com.company.ems.dto.position.PositionResponse;
import com.company.ems.entity.Position;
import com.company.ems.exception.ConflictException;
import com.company.ems.mapper.PositionMapper;
import com.company.ems.repository.PositionRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class PositionService {

    private final PositionRepository repository;
    private final PositionMapper mapper;

    @Inject
    public PositionService(PositionRepository repository, PositionMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    public PositionResponse create(CreatePositionRequest request) {

        if (repository.findByTitle(request.title()).isPresent()) {
            throw new ConflictException("Position with title '%s' already exists".formatted(request.title()));
        }

        Position position = new Position(request.title(), request.description());
        repository.persist(position);

        return mapper.toResponse(position);
    }

}
