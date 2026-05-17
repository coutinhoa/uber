package com.example.uber.controller.dto;

public record StartTripRequest(
        GeoLocation origin,
        GeoLocation destination
) {}
