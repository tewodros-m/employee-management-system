package com.company.ems.exception;

import java.time.LocalDateTime;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class GlobalExceptionMapper implements ExceptionMapper<ResourceNotFoundException> {

    @Override
    public Response toResponse(ResourceNotFoundException exception){
        ErrorResponse errorResponse = new ErrorResponse(false, exception.getMessage(), LocalDateTime.now());

        return Response.status(Response.Status.NOT_FOUND).entity(errorResponse).build();
    }
    
}
