package com.company.ems.dto.attendance;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import com.company.ems.enums.AttendanceStatus;

public record AttendanceResponse(

        UUID id,

        UUID employeeId,

        String employeeName,

        LocalDate date,

        LocalDateTime checkIn,

        LocalDateTime checkOut,

        BigDecimal workingHours,

        AttendanceStatus status,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

) {
}