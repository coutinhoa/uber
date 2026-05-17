package com.example.uber.domain;

import com.example.uber.domain.model.LocationSuggestion;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
class LocationSuggestionUseCaseImpl implements LocationSuggestionUseCase {

    private final RestClient restClient = RestClient.builder().build();

    @Value("${app.location.google.api-key:}")
    private String googleApiKey;

    @Override
    public List<LocationSuggestion> getSuggestions(String query) {
        if (!StringUtils.hasText(query)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "query parameter q is required");
        }

        JsonNode response = restClient.post()
                .uri("https://places.googleapis.com/v1/places:autocomplete")
                .contentType(MediaType.APPLICATION_JSON)
                .header("X-Goog-Api-Key", googleApiKey)
                .header(
                        "X-Goog-FieldMask",
                        "suggestions.placePrediction.place,suggestions.placePrediction.text.text"
                )
                .body("""
                        {
                          "input": "%s"
                        }
                        """.formatted(escapeJson(query)))
                .retrieve()
                .body(JsonNode.class);

        if (response == null || !response.has("suggestions")) {
            return List.of();
        }

        List<LocationSuggestion> suggestions = new ArrayList<>();
        for (JsonNode suggestion : response.get("suggestions")) {
            JsonNode prediction = suggestion.get("placePrediction");
            if (prediction == null) {
                continue;
            }

            suggestions.add(new LocationSuggestion(
                    "google",
                    normalizePlaceId(textValue(prediction.get("place"))),
                    textValue(prediction.path("text").get("text")),
                    null,
                    null
            ));
        }

        return suggestions;
    }

    private String textValue(JsonNode node) {
        return node == null || node.isNull() ? null : node.asText();
    }

    private String normalizePlaceId(String value) {
        if (value == null) {
            return null;
        }
        return value.startsWith("places/") ? value.substring("places/".length()) : value;
    }

    private String escapeJson(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
