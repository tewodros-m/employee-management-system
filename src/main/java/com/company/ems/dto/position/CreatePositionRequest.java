package com.company.ems.dto.position;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreatePositionRequest(
        @NotBlank(message = "Position title is required") @Size(max = 100, message = "Position title must not exceed 100 characters") String title,

        @Size(max = 255, message = "Position description must not exceed 255 characters") String description

) {
}
