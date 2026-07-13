package com.company.ems.dto.position;

import java.time.LocalDateTime;
import java.util.UUID;

public record PositionResponse(
        UUID id,
        String title,
        String description,
        LocalDateTime createdAt,
        LocalDateTime updatedAt) {
}
