package com.company.ems.exception;

import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.time.LocalDateTime;
import java.util.List;

@Provider
public class ValidationExceptionMapper
                implements ExceptionMapper<ConstraintViolationException> {

        @Override
        public Response toResponse(
                        ConstraintViolationException exception) {

                List<ValidationError> errors = exception.getConstraintViolations()
                                .stream()
                                .map(error -> new ValidationError(
                                                error.getPropertyPath().toString(),
                                                error.getMessage()))
                                .toList();

                ErrorResponse response = new ErrorResponse(
                                false,
                                "Validation failed",
                                errors,
                                LocalDateTime.now());

                return Response
                                .status(Response.Status.BAD_REQUEST)
                                .entity(response)
                                .build();
        }
}