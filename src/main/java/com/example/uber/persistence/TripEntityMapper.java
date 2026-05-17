package com.example.uber.persistence;

import com.example.uber.controller.dto.GeoLocation;
import com.example.uber.domain.model.Trip;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class TripEntityMapper {

    private final UserRepository  userRepository;

    public Trip toDomain(TripEntity tripEntity) {

        GeoLocation origin = new GeoLocation(
                tripEntity.getOriginLatitude(),
                tripEntity.getOriginLongitude()
        );

        GeoLocation destination = new GeoLocation(
                tripEntity.getDestinationLatitude(),
                tripEntity.getDestinationLongitude()
        );

        Trip trip = new Trip();
        trip.setId(tripEntity.getId());
        trip.setUserId(tripEntity.getUserEntity() != null
                ? tripEntity.getUserEntity().getId()
                : null);
        trip.setOrigin(origin);
        trip.setDestination(destination);
        trip.setTotalCost(tripEntity.getTotalCost());
        trip.setDistanceKm(tripEntity.getDistance());
        trip.setCreatedAt(tripEntity.getCreatedAt());

        return trip;
    }

    public TripEntity toEntity(Long userId, GeoLocation origin, GeoLocation destination, BigDecimal totalCost, BigDecimal distance) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        TripEntity tripEntity = new TripEntity();
        tripEntity.setUserEntity(user);
        tripEntity.setDestinationLatitude(destination.getLatitude());
        tripEntity.setDestinationLongitude(destination.getLongitude());
        tripEntity.setOriginLatitude(origin.getLatitude());
        tripEntity.setOriginLongitude(origin.getLongitude());
        tripEntity.setTotalCost(totalCost);
        tripEntity.setDistance(distance);
        return tripEntity;
    }
}
