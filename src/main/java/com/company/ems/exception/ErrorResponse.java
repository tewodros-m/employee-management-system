package com.company.ems.exception;

import java.time.LocalDateTime;
import java.util.List;

public record ErrorResponse(
                boolean success,
                String message,
                List<ValidationError> errors,
                LocalDateTime timestamp) {
}