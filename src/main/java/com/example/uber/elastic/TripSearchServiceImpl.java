package com.example.uber.elastic;

import com.example.uber.domain.model.Trip;
import org.opensearch.client.opensearch.OpenSearchClient;
import org.opensearch.client.opensearch.core.SearchResponse;
import org.opensearch.client.opensearch._types.GeoDistanceType;
import org.opensearch.client.opensearch._types.query_dsl.Query;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
class TripSearchServiceImpl implements TripSearchService {

    private static final String INDEX_NAME = "trips";

    private final OpenSearchClient client;
    private final TripSearchMapper tripSearchMapper;

    @Override
    public List<Trip> findTripsNear(Long userId, double lat, double lon, double radiusKm) {
        try {
            Query userFilter = Query.of(q -> q
                    .term(t -> t
                            .field("userId")
                            .value(v -> v.longValue(userId))
                    )
            );

            Query geoFilter = Query.of(q -> q
                    .geoDistance(g -> g
                            .field("origin")
                            .distance(radiusKm + "km")
                            .location(l -> l
                                    .latlon(ll -> ll.lat(lat).lon(lon))
                            )
                            .distanceType(GeoDistanceType.Arc)
                    )
            );

            SearchResponse<TripSearchDocument> response = client.search(s -> s
                            .index(INDEX_NAME)
                            .query(q -> q
                                    .bool(b -> b
                                            .filter(userFilter)
                                            .filter(geoFilter)
                                    )
                            ),
                    TripSearchDocument.class
            );

            return response.hits().hits().stream()
                    .map(hit -> hit.source())
                    .filter(source -> source != null)
                    .map(tripSearchMapper::toDomain)
                    .toList();

        } catch (IOException e) {
            throw new RuntimeException("Failed to search trips near point", e);
        }
    }
}
