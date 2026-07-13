package com.company.ems.resource;

import java.util.List;
import java.util.UUID;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;

import com.company.ems.dto.common.ApiResponse;
import com.company.ems.dto.common.PageResponse;
import com.company.ems.dto.department.CreateDepartmentRequest;
import com.company.ems.dto.department.DepartmentResponse;
import com.company.ems.dto.department.UpdateDepartmentRequest;
import com.company.ems.service.DepartmentService;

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

@Path("/api/v1/departments")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class DepartmentResource {
    private final DepartmentService departmentService;

    @Inject
    public DepartmentResource(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @POST
    @Operation(summary = "Create a new department", description = "Create a new department with the provided details.")
    @APIResponse(responseCode = "201", description = "Department created successfully")
    @APIResponse(responseCode = "409", description = "Department with the same name already exists")
    @APIResponse(responseCode = "400", description = "Bad request - validation failed")
    public Response create(@Valid CreateDepartmentRequest request) {
        DepartmentResponse response = departmentService.create(request);

        return Response.status(Status.CREATED).entity(response).build();
    }

    @GET
    @Path("/{id}")
    @Operation(summary = "Get department by ID", description = "Retrieve a department by its unique identifier.")
    @APIResponse(responseCode = "200", description = "Department found")
    @APIResponse(responseCode = "404", description = "Department not found")
    public ApiResponse<DepartmentResponse> getById(
            @Parameter(description = "Department UUID") @PathParam("id") UUID id) {

        return departmentService.getById(id);

    }

    // @GET
    // public ApiResponse<List<DepartmentResponse>> getAll() {

    // return departmentService.getAll();

    // }

    @GET
    @Operation(summary = "Get all departments", description = "Retrieve a paginated list of all departments.")
    @APIResponse(responseCode = "200", description = "Departments retrieved successfully")
    public ApiResponse<PageResponse<DepartmentResponse>> getAll(
            @DefaultValue("0") @QueryParam("page") int page,
            @DefaultValue("10") @QueryParam("size") int size,
            @QueryParam("search") String search) {

        return departmentService.getAll(page, size, search);

    }

    @PUT
    @Path("/{id}")
    @Operation(summary = "Update department by ID", description = "Update the details of an existing department by its unique identifier.")
    @APIResponse(responseCode = "200", description = "Department updated successfully")
    @APIResponse(responseCode = "404", description = "Department not found")
    @APIResponse(responseCode = "400", description = "Bad request - validation failed")
    @APIResponse(responseCode = "409", description = "Department with the same name already exists")
    public ApiResponse<DepartmentResponse> update(@PathParam("id") UUID id, @Valid UpdateDepartmentRequest request) {
        return departmentService.update(id, request);
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Delete department by ID", description = "Delete an existing department by its unique identifier.")
    @APIResponse(responseCode = "200", description = "Department deleted successfully")
    @APIResponse(responseCode = "404", description = "Department not found")
    public ApiResponse<Void> delete(@PathParam("id") UUID id) {
        return departmentService.delete(id);
    }

}
