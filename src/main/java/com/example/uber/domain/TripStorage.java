package com.example.uber.domain;

import com.example.uber.controller.dto.GeoLocation;
import com.example.uber.domain.model.Trip;
import com.example.uber.domain.model.User;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface TripStorage {

    Optional<User> findUserById(Long userId);

    List<Trip> findTripsByUserId(Long userId);

    Trip saveTrip(Long userId, GeoLocation origin, GeoLocation destination, BigDecimal totalCost, BigDecimal distance);
}
