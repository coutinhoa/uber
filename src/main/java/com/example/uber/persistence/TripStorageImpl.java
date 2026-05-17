package com.example.uber.persistence;

import com.example.uber.controller.dto.GeoLocation;
import com.example.uber.domain.TripStorage;
import com.example.uber.domain.model.Trip;
import com.example.uber.domain.model.User;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
class TripStorageImpl implements TripStorage {

    private final UserRepository userRepository;
    private final TripRepository tripRepository;
    private final UserEntityMapper userEntityMapper;
    private final TripEntityMapper tripEntityMapper;

    @Override
    public Optional<User> findUserById(Long userId) {
        return userRepository.findById(userId).map(userEntityMapper::toDomain);
    }

    @Override
    public List<Trip> findTripsByUserId(Long userId) {
        return tripRepository.findAllByUserEntityIdOrderByCreatedAtDesc(userId).stream()
                .map(tripEntityMapper::toDomain)
                .toList();
    }

    @Override
    public Trip saveTrip(Long userId, GeoLocation origin, GeoLocation destination, BigDecimal totalCost, BigDecimal distance) {
        TripEntity tripEntity= tripRepository.save(tripEntityMapper.toEntity(userId, origin, destination, totalCost, distance));
        return tripEntityMapper.toDomain(tripEntity);
    }
}
