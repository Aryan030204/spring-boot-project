package com.eventcraft.controller;

import com.eventcraft.model.Event;
import com.eventcraft.model.Feedback;
import com.eventcraft.model.Ticket;
import com.eventcraft.service.EventService;
import com.eventcraft.service.FeedbackService;
import com.eventcraft.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
public class AttendeeController {

    @Autowired
    private EventService eventService;

    @Autowired
    private TicketService ticketService;

    @Autowired
    private FeedbackService feedbackService;

    @GetMapping("/events/all")
    public ResponseEntity<List<Event>> showAllEvents() {
        return ResponseEntity.ok(eventService.getAllEvents());
    }

    @PostMapping("/event/{eventId}/book")
    public ResponseEntity<Ticket> bookTicket(@PathVariable String eventId, Principal principal) {
        String userId = "some-user-id"; // Placeholder
        Ticket ticket = new Ticket(eventId, userId, null, null); // Dates can be set in the service
        return ResponseEntity.ok(ticketService.bookTicket(ticket));
    }

    @DeleteMapping("/ticket/{eventId}/cancel")
    public ResponseEntity<Void> cancelTicket(@PathVariable String eventId, Principal principal) {
        String userId = "some-user-id"; // Placeholder
        ticketService.cancelTicket(eventId, userId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/event/{eventId}/feedback")
    public ResponseEntity<Feedback> giveFeedback(@PathVariable String eventId, @RequestBody Feedback feedback, Principal principal) {
        String userId = "some-user-id"; // Placeholder
        feedback.setEventId(eventId);
        feedback.setUserId(userId);
        return ResponseEntity.ok(feedbackService.giveFeedback(feedback));
    }

    @GetMapping("/me/events/booked")
    public ResponseEntity<List<Ticket>> getMyTickets(Principal principal) {
        String userId = "some-user-id"; // Placeholder
        return ResponseEntity.ok(ticketService.getMyTickets(userId));
    }
}
