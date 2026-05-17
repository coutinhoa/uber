package com.example.uber.domain.model;

public record Location(
        String street,
        String number,
        String city,
        String zip,
        String country
) {
}
