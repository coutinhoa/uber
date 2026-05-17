package com.example.uber.domain.model;

import com.example.uber.controller.dto.GeoLocation;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class Trip {
    private Long id;
    private Long userId;
    private GeoLocation origin;
    private GeoLocation destination;
    private BigDecimal totalCost;
    private BigDecimal distanceKm;
    private LocalDateTime createdAt;
}
