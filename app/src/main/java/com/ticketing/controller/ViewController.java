package com.ticketing.controller;

import com.ticketing.model.Event;
import com.ticketing.model.Ticket;
import com.ticketing.service.MainService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * MVC controller that serves Thymeleaf pages. All UI is now delivered by Spring Boot
 * so no external Python/static server is required.
 */
@Controller
public class ViewController {

    private final MainService mainService;

    public ViewController(MainService mainService) {
        this.mainService = mainService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("events", mainService.getAllEvents());
        model.addAttribute("today", LocalDate.now());
        return "home";
    }

    @GetMapping("/events/new")
    public String eventForm(Model model) {
        model.addAttribute("today", LocalDate.now());
        return "event-form";
    }

    @PostMapping("/events/new")
    public String createEvent(@RequestParam String name,
                              @RequestParam String date,
                              @RequestParam String location,
                              @RequestParam String ticketPrefix,
                              @RequestParam(required = false) String description,
                              RedirectAttributes redirectAttributes) {
        try {
            Event event = new Event();
            event.setName(name);
            event.setLocation(location);
            event.setTicketPrefix(ticketPrefix != null ? ticketPrefix.trim().toUpperCase() : null);
            event.setDescription(description);
            event.setDate(LocalDate.parse(date));
            mainService.createEvent(event);
            redirectAttributes.addFlashAttribute("message", "Event created successfully");
            redirectAttributes.addFlashAttribute("messageType", "success");
            return "redirect:/";
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("message", "Could not create event: " + ex.getMessage());
            redirectAttributes.addFlashAttribute("messageType", "danger");
            return "redirect:/events/new";
        }
    }

    @PostMapping("/events/{id}/delete")
    public String deleteEvent(@PathVariable UUID id, RedirectAttributes redirectAttributes) {
        mainService.deleteEvent(id);
        redirectAttributes.addFlashAttribute("message", "Event deleted");
        redirectAttributes.addFlashAttribute("messageType", "info");
        return "redirect:/manage";
    }

    @GetMapping("/tickets")
    public String ticketsPage(@RequestParam(required = false) UUID eventId,
                              Model model) {
        model.addAttribute("events", mainService.getAllEvents());
        model.addAttribute("selectedEventId", eventId);
        return "tickets";
    }

    @PostMapping("/tickets")
    public String generateTickets(@RequestParam UUID eventId,
                                  @RequestParam(defaultValue = "1") int quantity,
                                  Model model) {
        model.addAttribute("events", mainService.getAllEvents());
        model.addAttribute("selectedEventId", eventId);
        try {
            if (quantity <= 0 || quantity > 100) {
                throw new IllegalArgumentException("Quantity must be between 1 and 100");
            }
            List<Ticket> tickets = quantity == 1
                    ? List.of(mainService.generateTicket(eventId))
                    : mainService.generateMultipleTickets(eventId, quantity);
            model.addAttribute("tickets", tickets);
            model.addAttribute("message", String.format("Generated %d ticket(s)", tickets.size()));
            model.addAttribute("messageType", "success");
        } catch (Exception ex) {
            model.addAttribute("message", "Could not generate tickets: " + ex.getMessage());
            model.addAttribute("messageType", "danger");
        }
        return "tickets";
    }

    @GetMapping("/manage")
    public String manage(Model model) {
        List<Event> events = mainService.getAllEvents();
        Map<UUID, List<Ticket>> ticketsByEvent = new LinkedHashMap<>();
        for (Event event : events) {
            ticketsByEvent.put(event.getId(), mainService.getTicketsByEventId(event.getId()));
        }
        model.addAttribute("events", events);
        model.addAttribute("ticketsByEvent", ticketsByEvent);
        return "manage";
    }

    @PostMapping("/tickets/{id}/delete")
    public String deleteTicket(@PathVariable UUID id, RedirectAttributes redirectAttributes) {
        mainService.deleteTicket(id);
        redirectAttributes.addFlashAttribute("message", "Ticket deleted");
        redirectAttributes.addFlashAttribute("messageType", "info");
        return "redirect:/manage";
    }
}
