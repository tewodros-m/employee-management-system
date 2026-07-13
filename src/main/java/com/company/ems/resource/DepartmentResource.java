package com.company.ems.resource;

import java.util.List;
import java.util.UUID;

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
    public Response create(@Valid CreateDepartmentRequest request) {
        DepartmentResponse response = departmentService.create(request);

        return Response.status(Status.CREATED).entity(response).build();
    }

    @GET
    @Path("/{id}")
    public ApiResponse<DepartmentResponse> getById(
            @PathParam("id") UUID id) {

        return departmentService.getById(id);

    }

    // @GET
    // public ApiResponse<List<DepartmentResponse>> getAll() {

    // return departmentService.getAll();

    // }

    @GET
    public ApiResponse<PageResponse<DepartmentResponse>> getAll(
            @DefaultValue("0") @QueryParam("page") int page,
            @DefaultValue("10") @QueryParam("size") int size,
            @QueryParam("search") String search) {

        return departmentService.getAll(page, size, search);

    }

    @PUT
    @Path("/{id}")
    public ApiResponse<DepartmentResponse> update(@PathParam("id") UUID id, @Valid UpdateDepartmentRequest request) {
        return departmentService.update(id, request);
    }

    @DELETE
    @Path("/{id}")
    public ApiResponse<Void> delete(@PathParam("id") UUID id) {
        return departmentService.delete(id);
    }

}
