package com.example.uber.controller.dto;

public record TripCostRequest(
        GeoLocation origin,
        GeoLocation destination
) {
}
