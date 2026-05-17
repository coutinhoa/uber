package com.example.uber.controller;

import com.example.uber.controller.dto.GeoLocation;
import com.example.uber.controller.dto.TripResponse;
import com.example.uber.domain.model.Trip;
import org.springframework.stereotype.Component;

@Component
public class TripDtoMapper {

    public TripResponse toSummaryResponse(Trip trip) {
        return new TripResponse(
                trip.getId(),
                trip.getUserId(),
                new GeoLocation(trip.getOrigin().getLatitude(), trip.getOrigin().getLongitude()),
                new GeoLocation(trip.getDestination().getLatitude(), trip.getDestination().getLongitude()),
                trip.getTotalCost(),
                trip.getDistanceKm(),
                trip.getCreatedAt()
        );
    }
}
