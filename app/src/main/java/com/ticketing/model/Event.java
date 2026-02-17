package com.ticketing.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Event Entity - Represents an event in the ticketing system
 * This class maps to the 'events' table in the database
 */
@Entity
@Table(name = "events")
public class Event {

    // Primary key with UUID type
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    // Event name (required)
    @Column(nullable = false)
    private String name;

    // Event date (required)
    @Column(nullable = false)
    private LocalDate date;

    // Event location (required)
    @Column(nullable = false)
    private String location;

    // Event description
    @Column(length = 1000)
    private String description;

    // Ticket prefix for generating ticket numbers (e.g., "TECH", "MUSIC")
    @Column(length = 10)
    private String ticketPrefix;

    // Counter for ticket numbers
    @Column(name = "ticket_count")
    private Integer ticketCount = 0;

    // One-to-many relationship with tickets (cascade delete)
    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Ticket> tickets = new ArrayList<>();

    // Default constructor (required by JPA)
    public Event() {
    }

    // Constructor with parameters
    public Event(String name, LocalDate date, String location, String description, String ticketPrefix) {
        this.name = name;
        this.date = date;
        this.location = location;
        this.description = description;
        this.ticketPrefix = ticketPrefix;
        this.ticketCount = 0;
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTicketPrefix() {
        return ticketPrefix;
    }

    public void setTicketPrefix(String ticketPrefix) {
        this.ticketPrefix = ticketPrefix;
    }

    public Integer getTicketCount() {
        return ticketCount;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }

    public void setTicketCount(Integer ticketCount) {
        this.ticketCount = ticketCount;
    }
}
