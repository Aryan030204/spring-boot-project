package com.eventcraft.service;

import com.eventcraft.model.Event;
import com.eventcraft.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    public Event createEvent(Event event) {
        return eventRepository.save(event);
    }

    public Event updateEvent(String eventId, Event event) {
        Optional<Event> existingEvent = eventRepository.findById(eventId);
        if (existingEvent.isPresent()) {
            Event updatedEvent = existingEvent.get();
            updatedEvent.setName(event.getName());
            updatedEvent.setDescription(event.getDescription());
            // Add other fields to update
            return eventRepository.save(updatedEvent);
        }
        return null;
    }

    public void deleteEvent(String eventId) {
        eventRepository.deleteById(eventId);
    }

    public List<Event> getMyScheduledEvents(String userId) {
        return eventRepository.findByScheduledBy(userId);
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Event toggleRegistration(String eventId) {
        Optional<Event> event = eventRepository.findById(eventId);
        if (event.isPresent()) {
            Event updatedEvent = event.get();
            updatedEvent.setRegistrationOpen(!updatedEvent.isRegistrationOpen());
            return eventRepository.save(updatedEvent);
        }
        return null;
    }
}
