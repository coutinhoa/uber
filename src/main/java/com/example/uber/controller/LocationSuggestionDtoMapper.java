package com.example.uber.controller;

import com.example.uber.controller.dto.LocationSuggestionResponse;
import com.example.uber.domain.model.LocationSuggestion;
import org.springframework.stereotype.Component;

@Component
public class LocationSuggestionDtoMapper {

    public LocationSuggestionResponse toSuggestionResponse(LocationSuggestion suggestion) {
        return new LocationSuggestionResponse(
                suggestion.placeId(),
                suggestion.label()
        );
    }
}
