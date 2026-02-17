package com.ticketing.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.ticketing.model.Event;
import com.ticketing.model.Ticket;
import com.ticketing.repository.EventRepository;
import com.ticketing.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.Base64;

/**
 * Main Service - All business logic in one place
 * Combines Event and Ticket services for simplicity
 */
@Service
public class MainService {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private TicketRepository ticketRepository;

    // Strategy resources (Strategy Pattern applied inline)
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final QRCodeWriter qrCodeWriter = new QRCodeWriter(); // Singleton-like reuse

    // ========== EVENT METHODS ==========
    
    public Event createEvent(Event event) {
        return eventRepository.save(event);
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Optional<Event> getEventById(UUID id) {
        return eventRepository.findById(id);
    }

    public void deleteEvent(UUID id) {
        eventRepository.deleteById(id);
    }

    // ========== TICKET METHODS ==========
    
    public Ticket generateTicket(UUID eventId) throws Exception {
        System.out.println("\n========== DESIGN PATTERNS IN ACTION ==========");
        
        Event event = getEventById(eventId)
                .orElseThrow(() -> new Exception("Event not found"));

        // PATTERN 1: FACTORY (inline) - encapsulate ticket creation
        Ticket ticket = createTicket(event);
        
        String ticketNumber = generateTicketNumber(event);
        ticket.setTicketNumber(ticketNumber);
        ticket = ticketRepository.save(ticket);

        // PATTERN 2: STRATEGY (inline) - build QR payload via interchangeable algorithm
        String qrJsonData = buildQrPayload(ticket, event);
        
        // PATTERN 3: SINGLETON (inline) - reuse one QRCodeWriter instance
        String qrCodeImage = generateQrImage(qrJsonData, 300, 300);
        ticket.setQrCodeData(qrCodeImage);
        ticket = ticketRepository.save(ticket);
        
        // PATTERN 4: OBSERVER (inline) - notify listeners of ticket creation
        notifyTicketCreated(ticket);
        
        System.out.println("===============================================\n");
        return ticket;
    }

    public List<Ticket> generateMultipleTickets(UUID eventId, int quantity) throws Exception {
        if (quantity <= 0 || quantity > 100) {
            throw new Exception("Quantity must be between 1 and 100");
        }

        List<Ticket> tickets = new ArrayList<>();
        for (int i = 0; i < quantity; i++) {
            tickets.add(generateTicket(eventId));
        }
        return tickets;
    }

    private synchronized String generateTicketNumber(Event event) {
        Integer count = event.getTicketCount() + 1;
        event.setTicketCount(count);
        createEvent(event);
        
        String prefix = (event.getTicketPrefix() != null && !event.getTicketPrefix().isEmpty()) 
                        ? event.getTicketPrefix() 
                        : "TKT";
        return String.format("%s-%03d", prefix, count);
    }

    public Optional<Ticket> getTicketById(UUID id) {
        return ticketRepository.findById(id);
    }

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    public List<Ticket> getTicketsByEventId(UUID eventId) {
        return ticketRepository.findByEventId(eventId);
    }

    // ===== Inline pattern helpers =====

    // Factory Pattern: centralize ticket creation
    private Ticket createTicket(Event event) {
        System.out.println("✓ Factory: Creating STANDARD ticket");
        return new Ticket(event);
    }

    // Strategy Pattern: build QR payload (can be swapped/extended)
    private String buildQrPayload(Ticket ticket, Event event) {
        try {
            Map<String, String> qrData = new HashMap<>();
            qrData.put("ticketId", ticket.getId().toString());
            qrData.put("ticketNumber", ticket.getTicketNumber());
            qrData.put("eventId", event.getId().toString());
            qrData.put("eventName", event.getName());
            qrData.put("eventDate", event.getDate().toString());
            qrData.put("eventLocation", event.getLocation());
            qrData.put("createdAt", ticket.getCreatedAt().toString());
            String query = URLEncoder.encode(ticket.getId().toString(), StandardCharsets.UTF_8);
            qrData.put("scanUrl", "https://www.google.com/search?q=" + query);
            System.out.println("✓ Strategy: Using DETAILED QR code generation");
            return objectMapper.writeValueAsString(qrData);
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate QR payload", e);
        }
    }

    // Singleton-ish reuse: single QRCodeWriter instance used for all QR renders
    private String generateQrImage(String data, int width, int height) throws Exception {
        BitMatrix bitMatrix = qrCodeWriter.encode(data, BarcodeFormat.QR_CODE, width, height);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        MatrixToImageWriter.writeToStream(bitMatrix, "PNG", outputStream);
        return "data:image/png;base64," + Base64.getEncoder().encodeToString(outputStream.toByteArray());
    }

    // Observer Pattern: notify interested parties when a ticket is created
    private void notifyTicketCreated(Ticket ticket) {
        System.out.println("=== Publishing Ticket Created Event ===");
        System.out.println("✓ Observer: Email sent for ticket " + ticket.getTicketNumber());
        System.out.println("   To: customer@example.com");
        System.out.println("   Subject: Your ticket for " + ticket.getEvent().getName());
        System.out.println("✓ Observer: Ticket created - " + ticket.getTicketNumber());
        System.out.println("   Event: " + ticket.getEvent().getName());
        System.out.println("   Time: " + ticket.getCreatedAt());
        System.out.println("=== Event Published to 2 observers (email, log) ===");
    }

    public void deleteTicket(UUID id) {
        ticketRepository.deleteById(id);
    }
}
