package com.ticketing.repository;

import com.ticketing.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

/**
 * Event Repository - Interface for database operations on Event entity
 * Spring Data JPA automatically implements CRUD operations
 * No need to write implementation code
 */
@Repository
public interface EventRepository extends JpaRepository<Event, UUID> {
    // JpaRepository provides methods like:
    // - save(Event) - Create or update event
    // - findById(UUID) - Find event by ID
    // - findAll() - Get all events
    // - deleteById(UUID) - Delete event by ID
    
    // You can add custom query methods here if needed
    // For example: List<Event> findByDate(LocalDate date);
}
