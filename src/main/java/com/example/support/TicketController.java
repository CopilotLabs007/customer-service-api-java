package com.example.support;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/tickets")
@Tag(name = "Tickets", description = "Create and retrieve customer support tickets.")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping
    @Operation(
            summary = "Create a ticket",
            description = "Creates a ticket, assigns the next server-generated ID, and sets status to OPEN. "
                    + "All request fields are optional because no bean validation is currently applied."
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            description = "Ticket fields to create. The id and status values are ignored/overwritten by the server.",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Ticket.class),
                    examples = @ExampleObject(
                            name = "newTicket",
                            value = "{\"customerName\":\"Jane Doe\",\"subject\":\"Cannot log in\","
                                    + "\"description\":\"The customer receives an invalid password message.\"}"
                    )
            )
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Ticket created.",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Ticket.class),
                            examples = @ExampleObject(
                                    name = "createdTicket",
                                    value = "{\"id\":1,\"customerName\":\"Jane Doe\",\"subject\":\"Cannot log in\","
                                            + "\"description\":\"The customer receives an invalid password message.\","
                                            + "\"status\":\"OPEN\"}"
                            )
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Malformed JSON request body.")
    })
    public Ticket createTicket(@RequestBody Ticket ticket) {
        // Note: no validation is performed on the incoming ticket payload.
        return ticketService.createTicket(ticket);
    }

    @GetMapping
    @Operation(
            summary = "List tickets",
            description = "Returns all tickets currently held in memory. The list is empty when no tickets have been created."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Tickets returned.",
            content = @Content(
                    mediaType = "application/json",
                    array = @ArraySchema(schema = @Schema(implementation = Ticket.class)),
                    examples = @ExampleObject(
                            name = "ticketList",
                            value = "[{\"id\":1,\"customerName\":\"Jane Doe\",\"subject\":\"Cannot log in\","
                                    + "\"description\":\"The customer receives an invalid password message.\","
                                    + "\"status\":\"OPEN\"}]"
                    )
            )
    )
    public List<Ticket> getAllTickets() {
        return ticketService.getAllTickets();
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get a ticket",
            description = "Returns the ticket with the requested ID. Unknown IDs currently return HTTP 200 with an empty response body; "
                    + "the implementation does not emit a 404 response."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Ticket returned, or an empty body when the ID is unknown.",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Ticket.class),
                            examples = @ExampleObject(
                                    name = "ticket",
                                    value = "{\"id\":1,\"customerName\":\"Jane Doe\",\"subject\":\"Cannot log in\","
                                            + "\"description\":\"The customer receives an invalid password message.\","
                                            + "\"status\":\"OPEN\"}"
                            )
                    )
            ),
            @ApiResponse(responseCode = "400", description = "The path ID is not a valid number.")
    })
    public Ticket getTicketById(
            @Parameter(description = "Server-generated ticket ID.", example = "1", required = true)
            @PathVariable Long id) {
        // Note: no 404 handling - callers get an empty 200 body for unknown ids.
        return ticketService.getTicketById(id);
    }
}
