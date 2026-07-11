package com.company.ems.exception;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.time.LocalDateTime;

@Provider
public class GenericExceptionMapper
                implements ExceptionMapper<Exception> {

        @Override
        public Response toResponse(Exception exception) {

                exception.printStackTrace();

                ErrorResponse response = new ErrorResponse(
                                false,
                                "Internal server error",
                                null,
                                LocalDateTime.now());

                return Response
                                .status(Response.Status.INTERNAL_SERVER_ERROR)
                                .entity(response)
                                .build();
        }
}