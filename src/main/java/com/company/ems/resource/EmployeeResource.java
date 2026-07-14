package com.company.ems.resource;

import java.util.UUID;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;

import com.company.ems.dto.common.ApiResponse;
import com.company.ems.dto.common.PageResponse;
import com.company.ems.dto.employee.CreateEmployeeRequest;
import com.company.ems.dto.employee.EmployeeResponse;
import com.company.ems.dto.employee.UpdateEmployeeRequest;
import com.company.ems.service.EmployeeService;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;

@Path("/api/v1/employees")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EmployeeResource {

    private final EmployeeService employeeService;

    @Inject
    public EmployeeResource(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @POST
    @Operation(summary = "Create a new employee", description = "Creates a new employee with the provided details.")
    @APIResponse(responseCode = "201", description = "Employee created successfully")
    @APIResponse(responseCode = "400", description = "Invalid request data")
    @APIResponse(responseCode = "409", description = "Employee with the same email or employee number already exists")
    @APIResponse(responseCode = "404", description = "Department, position or manager not found")
    public Response create(@Valid CreateEmployeeRequest request) {
        return Response
                .status(Status.CREATED)
                .entity(employeeService.create(request))
                .build();
    }

    @GET
    @Path("/{id}")
    @Operation(summary = "Get employee by ID", description = "Retrieves the details of an employee by their ID.")
    @APIResponse(responseCode = "200", description = "Employee retrieved successfully")
    @APIResponse(responseCode = "404", description = "Employee not found")
    public ApiResponse<EmployeeResponse> getById(
            @Parameter(description = "Employee UUID") @PathParam("id") UUID id) {

        return employeeService.getById(id);
    }

    @GET
    @Operation(summary = "Get all employees", description = "Get all paginated employees.")
    @APIResponse(responseCode = "200", description = "Employees retrieved successfully")
    @APIResponse(responseCode = "404", description = "Employees not found")
    public ApiResponse<PageResponse<EmployeeResponse>> getAll(
            @QueryParam("page") @DefaultValue("0") int page,

            @DefaultValue("10") @QueryParam("size") int size,

            @QueryParam("search") String search) {

        return employeeService.getAll(page, size, search);
    }

    @PUT
    @Path("/{id}")
    @Operation(summary = "Update employee by ID", description = "Update employee details by their ID.")
    @APIResponse(responseCode = "200", description = "Employee updated successfully")
    @APIResponse(responseCode = "400", description = "Invalid request data")
    @APIResponse(responseCode = "404", description = "Employee, department, position or manager not found")
    public ApiResponse<EmployeeResponse> update(@PathParam("id") UUID id, @Valid UpdateEmployeeRequest request) {
        return employeeService.update(id, request);
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Deactivate employee by ID", description = "Mark an employee as inactive by their ID.")
    @APIResponse(responseCode = "200", description = "Employee deactivated successfully")
    @APIResponse(responseCode = "404", description = "Employee not found")
    public ApiResponse<Void> delete(@PathParam("id") UUID id) {
        return employeeService.delete(id);
    }

    @PATCH
    @Path("/{id}/activate")
    @Operation(summary = "Activate employee by ID", description = "Activate an inactive employee by their ID.")
    @APIResponse(responseCode = "200", description = "Employee activated successfully")
    @APIResponse(responseCode = "404", description = "Employee not found")
    public ApiResponse<Void> activate(@PathParam("id") UUID id) {
        return employeeService.activate(id);
    }
}
