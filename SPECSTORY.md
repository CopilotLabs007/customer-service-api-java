# Spec / Story: Customer Success Ticket API

Goal: Provide a minimal ticketing API for customer success teams to create and track support tickets.

Primary Endpoints

- POST /tickets
  - Request: JSON { customerName, subject, description }
  - Response: 201 Created with created ticket including `id` and `status` (OPEN)
  - Validation: `customerName` and `subject` required; return 400 on invalid input.

- GET /tickets
  - Response: 200 OK list of tickets

- GET /tickets/{id}
  - Response: 200 OK with ticket when found
  - 404 Not Found when ticket id does not exist

Acceptance Criteria

- Creating a ticket with missing required fields returns 400 and validation message.
- Fetching unknown ticket id returns 404.
- API documented via OpenAPI stub (future task).

Notes

- Current implementation uses an in-memory store; persistence is out of scope for this demo.
- Tests should cover happy paths and negative cases (validation, 404).
