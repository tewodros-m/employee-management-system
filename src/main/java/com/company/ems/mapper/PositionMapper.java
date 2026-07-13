package com.company.ems.mapper;

import com.company.ems.dto.position.PositionResponse;
import com.company.ems.entity.Position;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PositionMapper {

    public PositionResponse toResponse(Position position) {
        return new PositionResponse(
                position.getId(),
                position.getTitle(),
                position.getDescription(),
                position.getCreatedAt(),
                position.getUpdatedAt());
    }
}
