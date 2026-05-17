package com.example.uber.domain;

import com.example.uber.controller.dto.GeoLocation;
import com.example.uber.domain.model.Trip;
import com.example.uber.domain.model.User;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import com.example.uber.elastic.TripIndexer;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
@RequiredArgsConstructor
public class TripUseCaseImpl implements TripUseCase {

    private final TripStorage tripStorage;
    private final TripIndexer tripIndexer;

    private static final BigDecimal DEFAULT_BASE_FARE = BigDecimal.valueOf(4.00);
    private static final BigDecimal DEFAULT_COST_PER_KILOMETER = BigDecimal.valueOf(1.50);
    private static final BigDecimal DEFAULT_SURGE_MULTIPLIER = BigDecimal.valueOf(1.2);
    private static final double EARTH_RADIUS_KM = 6371.0;

    @Override
    @Transactional(readOnly = true)
    public List<Trip> getTripsForUser(Long userId) {
        User user = tripStorage.findUserById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        return tripStorage.findTripsByUserId(user.id());
    }

    @Override
    public BigDecimal calculateTripCost(GeoLocation origin, GeoLocation destination) {

        double distance = getDistanceInKm(origin, destination);

        BigDecimal distanceKm = BigDecimal.valueOf(distance);
        BigDecimal distanceCost = DEFAULT_COST_PER_KILOMETER.multiply(distanceKm);
        BigDecimal subtotal = DEFAULT_BASE_FARE.add(distanceCost);

        return subtotal.multiply(DEFAULT_SURGE_MULTIPLIER)
                .setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public Trip saveTrip(Long userId, GeoLocation origin, GeoLocation destination) {
        BigDecimal totalCost = calculateTripCost(origin, destination);
        double distance  = getDistanceInKm(origin, destination);
        BigDecimal distanceKm = BigDecimal.valueOf(distance)
                .setScale(3, RoundingMode.HALF_UP);
        Trip savedTrip = tripStorage.saveTrip(userId, origin, destination, totalCost, distanceKm);

        tripIndexer.indexTrip(savedTrip);
        return savedTrip;
    }


    private double getDistanceInKm(GeoLocation origin, GeoLocation destination) {

        double lat1 = Math.toRadians(origin.getLatitude());
        double lon1 = Math.toRadians(origin.getLongitude());
        double lat2 = Math.toRadians(destination.getLatitude());
        double lon2 = Math.toRadians(destination.getLongitude());

        double dLat = lat2 - lat1;
        double dLon = lon2 - lon1;

        double a = Math.pow(Math.sin(dLat / 2), 2)
                + Math.cos(lat1) * Math.cos(lat2)
                * Math.pow(Math.sin(dLon / 2), 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        //atan2 is often preferred because it handles floating-point edge cases more gracefully when a is very close to 1.
        //double c = 2 * Math.asin(Math.sqrt(a));
        return EARTH_RADIUS_KM * c;
    }
}
