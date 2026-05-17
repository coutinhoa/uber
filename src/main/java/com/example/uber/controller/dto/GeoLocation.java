package com.example.uber.controller.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class GeoLocation {

        @JsonProperty("lat")
        @JsonAlias("latitude")
        private double latitude;

        @JsonProperty("lon")
        @JsonAlias("longitude")
        private double longitude;

        public GeoLocation(double latitude, double longitude) {
                if (latitude < -90 || latitude > 90) {
                        throw new IllegalArgumentException("Invalid latitude");
                }
                if (longitude < -180 || longitude > 180) {
                        throw new IllegalArgumentException("Invalid longitude");
                }
                this.latitude = latitude;
                this.longitude = longitude;
        }
}
