package com.company.ems.dto.attendance;

import java.util.UUID;

import io.smallrye.common.constraint.NotNull;

public record CheckOutRequest(
        @NotNull UUID employeeId) {
}
