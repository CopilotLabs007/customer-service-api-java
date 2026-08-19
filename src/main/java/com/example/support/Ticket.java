package com.example.support;

/**
 * Represents a customer support ticket.
 * Note: no validation constraints are applied to the fields yet.
 */
public class Ticket {

    private Long id;
    private String customerName;
    private String subject;
    private String description;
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
