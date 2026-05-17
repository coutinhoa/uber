package com.example.uber.domain.model;

public record LocationSuggestion(
        String provider,
        String placeId,
        String label,
        Double latitude,
        Double longitude
) {
}
