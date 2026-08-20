package com.example.support;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class RootController {

    private final TicketService ticketService;

    public RootController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping("/")
    public List<Ticket> getAllTickets() {
        return ticketService.getAllTickets();
    }
}
