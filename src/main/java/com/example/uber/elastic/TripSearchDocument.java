package com.example.uber.elastic;

import com.example.uber.controller.dto.GeoLocation;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class TripSearchDocument {

    private Long tripId;
    private Long userId;
    private GeoLocation origin;
    private GeoLocation destination;
    private BigDecimal totalCost;
    private BigDecimal distance;
    private LocalDateTime createdAt;
}
