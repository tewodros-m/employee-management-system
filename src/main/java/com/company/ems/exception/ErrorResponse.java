package com.company.ems.exception;

import java.time.LocalDateTime;

public record ErrorResponse(
    boolean success,
    String message,
    LocalDateTime timestamp
) {
    
}
