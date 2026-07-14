package com.company.ems.resource;

import java.util.UUID;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;

import com.company.ems.dto.common.ApiResponse;
import com.company.ems.dto.common.PageResponse;
import com.company.ems.dto.position.CreatePositionRequest;
import com.company.ems.dto.position.PositionResponse;
import com.company.ems.dto.position.UpdatePositionRequest;
import com.company.ems.service.PositionService;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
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
        return Response
                .status(Status.CREATED)
                .entity(positionService.create(request))
                .build();
    }

    @GET
    @Path("/{id}")
    @Operation(summary = "Get position by ID", description = "Retrieves a position by its unique identifier.")
    @APIResponse(responseCode = "200", description = "Position retrieved successfully")
    @APIResponse(responseCode = "404", description = "Position not found")
    public ApiResponse<PositionResponse> getById(@PathParam("id") UUID id) {
        return positionService.getById(id);
    }

    @GET
    @Operation(summary = "Get all positions", description = "Get all paginated positions.")
    @APIResponse(responseCode = "200", description = "Positions retrieved successfully")
    public ApiResponse<PageResponse<PositionResponse>> getAll(
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("size") @DefaultValue("10") int size,
            @QueryParam("search") String search) {
        return positionService.getAll(page, size, search);
    }

    @PUT
    @Path("/{id}")
    @Operation(summary = "Update position by ID", description = "Updates a position by its unique identifier.")
    @APIResponse(responseCode = "200", description = "Position updated successfully")
    @APIResponse(responseCode = "404", description = "Position not found")
    @APIResponse(responseCode = "400", description = "Bad request - validation failed")
    @APIResponse(responseCode = "409", description = "Position with the same title already exists")
    public ApiResponse<PositionResponse> update(
            @PathParam("id") UUID id,
            @Valid UpdatePositionRequest request) {
        return positionService.update(id, request);
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Delete position by ID", description = "Deletes a position by its unique identifier.")
    @APIResponse(responseCode = "200", description = "Position deleted successfully")
    @APIResponse(responseCode = "404", description = "Position not found")
    public ApiResponse<Void> delete(@PathParam("id") UUID id) {
        return positionService.delete(id);
    }

}
