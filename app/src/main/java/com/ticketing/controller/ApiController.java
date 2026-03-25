package com.ticketing.controller;

import com.ticketing.model.Event;
import com.ticketing.model.Ticket;
import com.ticketing.service.MainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * ═══════════════════════════════════════════════════════════════════════════════
 * API CONTROLLER - Presentation Layer
 * ═══════════════════════════════════════════════════════════════════════════════
 * 
 * 📌 SERVICE LAYER PATTERN IN ACTION:
 *    - This controller ONLY handles HTTP requests and responses
 *    - ALL business logic is delegated to MainService (see service/ module)
 *    - This clear separation makes code maintainable and reusable
 * 
 * 📌 MODULE PATTERN:
 *    - Controller module uses service module (dependency injection)
 *    - Service module uses repository & model modules
 *    - Each module only knows about its dependencies, not its dependents
 * 
 * 📌 EXAMPLE: When POST /api/tickets/{eventId} is called:
 *    1. Controller receives HTTP request
 *    2. Delegates to mainService.generateTicket()
 *    3. Service generates ticket, QR code, and notifies observers
 *    4. Controller returns HTTP response
 * ═══════════════════════════════════════════════════════════════════════════════
 */
@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api") // prefix API routes to avoid collision with MVC views
public class ApiController {

    // ✓ SERVICE LAYER: Injected service handles all business logic
    @Autowired
    private MainService mainService;

    // ========== EVENT ENDPOINTS ==========
    
    @PostMapping("/events")
    public ResponseEntity<Event> createEvent(@RequestBody Event event) {
        Event createdEvent = mainService.createEvent(event);
        return ResponseEntity.ok(createdEvent);
    }

    @GetMapping("/events")
    public ResponseEntity<List<Event>> getAllEvents() {
        return ResponseEntity.ok(mainService.getAllEvents());
    }

    @GetMapping("/events/{id}")
    public ResponseEntity<Event> getEventById(@PathVariable UUID id) {
        return mainService.getEventById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/events/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable UUID id) {
        mainService.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }

    // ========== TICKET ENDPOINTS ==========
    
    @PostMapping("/tickets/{eventId}")
    public ResponseEntity<?> generateTicket(@PathVariable UUID eventId) {
        try {
            Ticket ticket = mainService.generateTicket(eventId);
            return ResponseEntity.ok(ticket);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/tickets/{eventId}/bulk")
    public ResponseEntity<?> generateMultipleTickets(
            @PathVariable UUID eventId,
            @RequestBody Map<String, Integer> request) {
        try {
            int quantity = request.getOrDefault("quantity", 1);
            List<Ticket> tickets = mainService.generateMultipleTickets(eventId, quantity);
            return ResponseEntity.ok(tickets);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/tickets/{id}")
    public ResponseEntity<Ticket> getTicketById(@PathVariable UUID id) {
        return mainService.getTicketById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/tickets")
    public ResponseEntity<List<Ticket>> getAllTickets() {
        return ResponseEntity.ok(mainService.getAllTickets());
    }

    @GetMapping("/tickets/event/{eventId}")
    public ResponseEntity<List<Ticket>> getTicketsByEventId(@PathVariable UUID eventId) {
        return ResponseEntity.ok(mainService.getTicketsByEventId(eventId));
    }

    @DeleteMapping("/tickets/{id}")
    public ResponseEntity<Void> deleteTicket(@PathVariable UUID id) {
        mainService.deleteTicket(id);
        return ResponseEntity.noContent().build();
    }
}
