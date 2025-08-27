package com.eventcraft.service;

import com.eventcraft.model.Ticket;
import com.eventcraft.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    public Ticket bookTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    public void cancelTicket(String eventId, String userId) {
        ticketRepository.deleteByEventIdAndUserId(eventId, userId);
    }

    public List<Ticket> getMyTickets(String userId) {
        return ticketRepository.findByUserId(userId);
    }
}
