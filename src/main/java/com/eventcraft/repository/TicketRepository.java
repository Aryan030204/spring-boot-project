package com.eventcraft.repository;

import com.eventcraft.model.Ticket;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface TicketRepository extends MongoRepository<Ticket, String> {
    List<Ticket> findByUserId(String userId);
    void deleteByEventIdAndUserId(String eventId, String userId);
}
