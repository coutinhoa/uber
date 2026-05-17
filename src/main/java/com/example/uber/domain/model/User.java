package com.example.uber.domain.model;

import java.time.LocalDateTime;

public record User(
        Long id,
        String name,
        String email,
        LocalDateTime createdAt
) {
}
