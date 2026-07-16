package com.company.ems.resource;

import java.time.LocalDate;
import java.util.UUID;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;

import com.company.ems.dto.attendance.AttendanceResponse;
import com.company.ems.dto.attendance.CheckInRequest;
import com.company.ems.dto.attendance.CheckOutRequest;
import com.company.ems.dto.common.ApiResponse;
import com.company.ems.dto.common.PageResponse;
import com.company.ems.service.AttendanceService;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("/api/v1/attendance")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AttendanceResource {

    private final AttendanceService attendanceService;

    @Inject
    public AttendanceResource(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @POST
    @Path("/check-in")
    @Operation(summary = "Employee check in", description = "Records today's check-in for an employee.")
    @APIResponse(responseCode = "200", description = "Check-in successful")
    @APIResponse(responseCode = "404", description = "Employee not found")
    @APIResponse(responseCode = "409", description = "Already checked in")
    public ApiResponse<AttendanceResponse> checkIn(
            @Valid CheckInRequest request) {

        return attendanceService.checkIn(request);
    }

    @POST
    @Path("/check-out")
    @Operation(summary = "Employee check out", description = "Records today's check-out for an employee.")
    @APIResponse(responseCode = "200", description = "Check-out successful")
    @APIResponse(responseCode = "404", description = "Employee not found")
    @APIResponse(responseCode = "409", description = "Employee has not checked in or has already checked out")
    public ApiResponse<AttendanceResponse> checkOut(
            @Valid CheckOutRequest request) {

        return attendanceService.checkOut(request);
    }

    @GET
    @Path("/employee/{employeeId}")
    @Operation(summary = "Get employee attendance history", description = "Returns paginated attendance history for an employee.")
    public ApiResponse<PageResponse<AttendanceResponse>> getEmployeeAttendance(

            @PathParam("employeeId") UUID employeeId,

            @QueryParam("page") @DefaultValue("0") int page,

            @QueryParam("size") @DefaultValue("10") int size) {

        return attendanceService.getEmployeeAttendance(
                employeeId,
                page,
                size);
    }

    @GET
    public ApiResponse<PageResponse<AttendanceResponse>> getByDate(

            @QueryParam("date") LocalDate date,

            @QueryParam("page") @DefaultValue("0") int page,

            @QueryParam("size") @DefaultValue("10") int size) {

        return attendanceService.getByDate(
                date,
                page,
                size);
    }
}