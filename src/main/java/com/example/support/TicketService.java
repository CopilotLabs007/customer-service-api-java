package com.example.support;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TicketService {

    private final Map<Long, Ticket> tickets = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public Ticket createTicket(Ticket ticket) {
        long id = idGenerator.incrementAndGet();
        ticket.setId(id);
        ticket.setStatus("OPEN");
        tickets.put(id, ticket);
        return ticket;
    }

    public List<Ticket> getAllTickets() {
        return new ArrayList<>(tickets.values());
    }

    public Ticket getTicketById(Long id) {
        // Note: returns null when not found instead of signaling a proper 404.
        return tickets.get(id);
    }
}
