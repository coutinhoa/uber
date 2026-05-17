package com.example.uber.elastic;

import com.example.uber.controller.dto.GeoLocation;
import com.example.uber.domain.model.Trip;
import org.springframework.stereotype.Component;

@Component
public class TripSearchMapper {

    public Trip toDomain(TripSearchDocument doc) {
        Trip trip = new Trip();
        trip.setId(doc.getTripId());
        trip.setUserId(doc.getUserId());
        trip.setOrigin(new GeoLocation(doc.getOrigin().getLatitude(), doc.getOrigin().getLongitude()));
        trip.setTotalCost(doc.getTotalCost());
        trip.setDistanceKm(doc.getDistance());
        trip.setCreatedAt(doc.getCreatedAt());
        return trip;
    }
}
