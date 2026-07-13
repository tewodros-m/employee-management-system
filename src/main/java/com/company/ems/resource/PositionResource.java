package com.company.ems.resource;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;

import com.company.ems.dto.position.CreatePositionRequest;
import com.company.ems.dto.position.PositionResponse;
import com.company.ems.service.PositionService;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;

@Path("/api/v1/positions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PositionResource {
    private final PositionService positionService;

    @Inject
    public PositionResource(PositionService positionService) {
        this.positionService = positionService;
    }

    @POST
    @Operation(summary = "Create a new position", description = "Creates a new position with the provided title and description.")
    @APIResponse(responseCode = "201", description = "Position created successfully")
    @APIResponse(responseCode = "409", description = "Position with the same title already exists")
    @APIResponse(responseCode = "400", description = "Bad request - validation failed")
    public Response create(@Valid CreatePositionRequest request) {
        PositionResponse response = positionService.create(request);
        return Response.status(Status.CREATED).entity(response).build();
    }



}
