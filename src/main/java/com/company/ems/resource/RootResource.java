package com.company.ems.resource;

import java.time.LocalDateTime;

import com.company.ems.dto.common.ApiResponse;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/")
@Produces(MediaType.APPLICATION_JSON)
public class RootResource {

    @GET
    public ApiResponse<String> health() {
        return new ApiResponse<>(
                true,
                "Employee management system is running",
                "OK",
                LocalDateTime.now());
    }
}