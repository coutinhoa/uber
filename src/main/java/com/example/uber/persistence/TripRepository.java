package com.example.uber.persistence;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TripRepository extends JpaRepository<TripEntity, Long> {

    List<TripEntity> findAllByUserEntityIdOrderByCreatedAtDesc(Long userId);
}
