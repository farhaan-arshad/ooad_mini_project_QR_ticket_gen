package com.ticketing.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Ticket Entity - Represents a ticket in the ticketing system
 * This class maps to the 'tickets' table in the database
 * Each ticket is linked to one event
 */
@Entity
@Table(name = "tickets")
public class Ticket {

    // Primary key with UUID type
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    // Foreign key reference to Event
    // Many tickets can belong to one event
    @ManyToOne
    @JoinColumn(name = "event_id", nullable = false)
    @JsonIgnoreProperties("tickets") // include event but ignore tickets to prevent cycle
    private Event event;

    // Timestamp when ticket was created
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // QR code data stored as base64 string
    @Column(length = 10000)
    private String qrCodeData;

    // Ticket number with prefix (e.g., "TECH-001", "MUSIC-042")
    @Column(name = "ticket_number", unique = true)
    private String ticketNumber;

    // Default constructor (required by JPA)
    public Ticket() {
    }

    // Constructor with parameters
    public Ticket(Event event) {
        this.event = event;
        this.createdAt = LocalDateTime.now();
    }

    // Automatically set timestamp before persisting to database
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Event getEvent() {
        return event;
    }

    public void setEvent(Event event) {
        this.event = event;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getQrCodeData() {
        return qrCodeData;
    }

    public void setQrCodeData(String qrCodeData) {
        this.qrCodeData = qrCodeData;
    }

    public String getTicketNumber() {
        return ticketNumber;
    }

    public void setTicketNumber(String ticketNumber) {
        this.ticketNumber = ticketNumber;
    }
}
