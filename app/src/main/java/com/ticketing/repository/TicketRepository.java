package com.ticketing.repository;

import com.ticketing.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Ticket Repository - Interface for database operations on Ticket entity
 * Spring Data JPA automatically implements CRUD operations
 * No need to write implementation code
 */
@Repository
public interface TicketRepository extends JpaRepository<Ticket, UUID> {
    // JpaRepository provides methods like:
    // - save(Ticket) - Create or update ticket
    // - findById(UUID) - Find ticket by ID
    // - findAll() - Get all tickets
    // - deleteById(UUID) - Delete ticket by ID
    
    // Custom query methods
    List<Ticket> findByEventId(UUID eventId);
}
