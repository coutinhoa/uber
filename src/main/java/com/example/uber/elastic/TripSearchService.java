package com.example.uber.elastic;

import com.example.uber.domain.model.Trip;

import java.util.List;

public interface TripSearchService {
    List<Trip> findTripsNear(Long userId, double lat, double lon, double radiusKm);
}
