package com.example.uber.domain;

import com.example.uber.domain.model.Location;
import com.example.uber.domain.model.LocationSuggestion;
import java.util.List;

public interface LocationSuggestionUseCase {

    List<LocationSuggestion> getSuggestions(String query);
}
