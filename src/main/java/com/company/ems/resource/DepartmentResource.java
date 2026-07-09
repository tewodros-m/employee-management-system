package com.company.ems.resource;

import com.company.ems.dto.department.CreateDepartmentRequest;
import com.company.ems.dto.department.DepartmentResponse;
import com.company.ems.service.DepartmentService;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;

@Path("/api/v1/departments")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class DepartmentResource {
    private final DepartmentService departmentService;

    @Inject
    public DepartmentResource(DepartmentService departmentService){
        this.departmentService = departmentService;
    }

    @POST
    public Response create(@Valid CreateDepartmentRequest request){
        DepartmentResponse response = departmentService.create(request);

        return Response.status(Status.CREATED).entity(response).build();
    }


}
