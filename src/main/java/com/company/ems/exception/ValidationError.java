package com.company.ems.exception;

public record ValidationError(
                String field,
                String message) {
}