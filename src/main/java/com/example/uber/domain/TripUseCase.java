package com.example.uber.domain;

import com.example.uber.controller.dto.GeoLocation;
import com.example.uber.domain.model.Trip;

import java.math.BigDecimal;
import java.util.List;

public interface TripUseCase {

    List<Trip> getTripsForUser(Long userId);

    BigDecimal calculateTripCost(GeoLocation origin, GeoLocation destination);

    Trip saveTrip(Long userId, GeoLocation origin, GeoLocation destination);
}
