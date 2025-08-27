package com.eventcraft.controller;

import com.eventcraft.model.Event;
import com.eventcraft.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
public class OrganizerController {

    @Autowired
    private EventService eventService;

    @PostMapping("/event/create")
    public ResponseEntity<Event> createEvent(@RequestBody Event event, Principal principal) {
        // Set the scheduledBy field with the current user's ID
        String userId = "some-user-id"; // Placeholder
        event.setScheduledBy(userId);
        return ResponseEntity.ok(eventService.createEvent(event));
    }

    @PutMapping("/event/{eventId}")
    public ResponseEntity<Event> updateEvent(@PathVariable String eventId, @RequestBody Event event) {
        return ResponseEntity.ok(eventService.updateEvent(eventId, event));
    }

    @DeleteMapping("/event/{eventId}")
    public ResponseEntity<Void> deleteEvent(@PathVariable String eventId) {
        eventService.deleteEvent(eventId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/me/events/scheduled")
    public ResponseEntity<List<Event>> getMyScheduledEvents(Principal principal) {
        String userId = "some-user-id"; // Placeholder
        return ResponseEntity.ok(eventService.getMyScheduledEvents(userId));
    }

    @PatchMapping("/me/events/{eventId}/toggle")
    public ResponseEntity<Event> toggleRegistrations(@PathVariable String eventId) {
        return ResponseEntity.ok(eventService.toggleRegistration(eventId));
    }
}
