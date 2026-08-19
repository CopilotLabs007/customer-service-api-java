package com.example.support;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class TicketServiceTest {

    private final TicketService ticketService = new TicketService();

    @Test
    void createTicket_assignsIdAndOpenStatus() {
        Ticket ticket = new Ticket();
        ticket.setCustomerName("Jane Doe");
        ticket.setSubject("Cannot log in");

        Ticket created = ticketService.createTicket(ticket);

        assertNotNull(created.getId());
        assertEquals("OPEN", created.getStatus());
    }

    @Test
    void getTicketById_returnsCreatedTicket() {
        Ticket ticket = new Ticket();
        ticket.setCustomerName("John Smith");
        Ticket created = ticketService.createTicket(ticket);

        Ticket fetched = ticketService.getTicketById(created.getId());

        assertEquals(created.getId(), fetched.getId());
    }

    // TODO: no coverage yet for getAllTickets, unknown ids, or invalid input.
}
