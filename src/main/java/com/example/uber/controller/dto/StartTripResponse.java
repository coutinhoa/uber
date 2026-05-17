package com.example.uber.controller.dto;

import java.math.BigDecimal;

public record StartTripResponse(
        Long tripId,
        BigDecimal estimatedCost,
        BigDecimal distanceKm
) {}
