package com.company.ems.exception;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.time.LocalDateTime;

@Provider
public class ConflictExceptionMapper
                implements ExceptionMapper<ConflictException> {

        @Override
        public Response toResponse(ConflictException exception) {

                ErrorResponse response = new ErrorResponse(
                                false,
                                exception.getMessage(),
                                null,
                                LocalDateTime.now());

                return Response
                                .status(Response.Status.CONFLICT)
                                .entity(response)
                                .build();
        }
}