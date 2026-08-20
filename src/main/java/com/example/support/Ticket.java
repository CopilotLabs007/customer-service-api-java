package com.example.support;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Represents a customer support ticket.
 * Note: no validation constraints are applied to the fields yet.
 */
@Schema(description = "Customer support ticket. Request fields are optional because the API currently performs no bean validation.")
public class Ticket {

    @Schema(description = "Server-generated ticket identifier.", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Name of the customer who submitted the ticket.", example = "Jane Doe 2026", nullable = true)
    private String customerName;

    @Schema(description = "Short summary of the issue.", example = "Cannot log in", nullable = true)
    private String subject;

    @Schema(description = "Detailed description of the issue.", example = "The customer receives an invalid password message with valid credentials.", nullable = true)
    private String description;

    @Schema(description = "Ticket status. The create endpoint overwrites this value with OPEN.", example = "OPEN", accessMode = Schema.AccessMode.READ_ONLY)
    private String status;

    public Ticket() {
    }

    public Ticket(Long id, String customerName, String subject, String description, String status) {
        this.id = id;
        this.customerName = customerName;
        this.subject = subject;
        this.description = description;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
