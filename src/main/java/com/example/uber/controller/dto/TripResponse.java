package com.example.uber.controller.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TripResponse(
        Long id,
        Long userId,
        GeoLocation origin,
        GeoLocation destination,
        BigDecimal totalCost,
        BigDecimal distance,
        LocalDateTime createdAt
) {
}
