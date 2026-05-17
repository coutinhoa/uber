package com.example.uber.controller;

import com.example.uber.controller.dto.*;
import com.example.uber.elastic.TripSearchService;
import com.example.uber.domain.LocationSuggestionUseCase;
import com.example.uber.domain.TripUseCase;

import java.math.BigDecimal;
import java.util.List;

import com.example.uber.domain.model.Trip;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class UberController {

    private final TripUseCase tripUseCase;
    private final LocationSuggestionUseCase locationSuggestionUseCase;
    private final TripDtoMapper tripDtoMapper;
    private final LocationSuggestionDtoMapper locationSuggestionDtoMapper;
    private final TripSearchService tripSearchService;

    @GetMapping("/locations/suggestions")
    public List<LocationSuggestionResponse> getLocationSuggestions(
            @RequestParam("q") String query
    ) {
        return locationSuggestionUseCase.getSuggestions(query).stream()
                .map(locationSuggestionDtoMapper::toSuggestionResponse)
                .toList();
    }

    //FE would sedn the lat and long using the placeId and we would calculate the cost based on that
    @PostMapping("/trip/cost/calculate")
    public BigDecimal calculateTripCost(@RequestBody TripCostRequest tripCostRequest) {
        return tripUseCase.calculateTripCost(tripCostRequest.origin(), tripCostRequest.destination());
    }

    @PostMapping("/users/{userId}/trip/start")
    public StartTripResponse startTrip(
            @PathVariable Long userId,
            @RequestBody StartTripRequest request) {

        Trip trip = tripUseCase.saveTrip(
                userId,
                request.origin(),
                request.destination()
        );

        return new StartTripResponse(
                trip.getId(),
                trip.getTotalCost(),
                trip.getDistanceKm()
        );
    }

    /*
    @GetMapping
    public Position getPositionFromPlaceId(@RequestBody String placeId) {
        return tripUseCase.getPosition(placeId);
    }*/

    @GetMapping("/users/{userId}/trips")
    public List<TripResponse> getTripsForUser(@PathVariable Long userId) {
        return tripUseCase.getTripsForUser(userId).stream()
                .map(tripDtoMapper::toSummaryResponse)
                .toList();
    }

    @GetMapping("/trips/search/nearby")
    public List<Trip> findNearbyTrips(
            @RequestParam Long userId,
            @RequestParam double lat,
            @RequestParam double lon,
            @RequestParam double radiusKm) {

        return tripSearchService.findTripsNear(userId, lat, lon, radiusKm);
    }
}
