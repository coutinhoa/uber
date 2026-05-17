package com.example.uber.elastic;

import com.example.uber.domain.model.Trip;
import lombok.RequiredArgsConstructor;
import org.opensearch.client.opensearch.OpenSearchClient;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TripIndexer {

    private final OpenSearchClient openSearchClient;

    public void indexTrip(Trip trip) {
        try {
            TripSearchDocument document = new TripSearchDocument();
            document.setTripId(trip.getId());
            document.setUserId(trip.getUserId());
            document.setOrigin(trip.getOrigin());
            document.setDestination(trip.getDestination());
            document.setTotalCost(trip.getTotalCost());
            document.setDistance(trip.getDistanceKm());
            document.setCreatedAt(trip.getCreatedAt());

            openSearchClient.index(i -> i
                    .index("trips")
                    .id(trip.getId().toString())
                    .document(document)
            );
        } catch (Exception e) {
            throw new RuntimeException("Failed to index trip in OpenSearch", e);
        }
    }
}