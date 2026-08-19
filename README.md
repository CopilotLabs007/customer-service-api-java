# Customer Success Ticket API

A minimal Spring Boot REST API for managing customer support tickets.

## Endpoints

| Method | Path            | Description             |
|--------|-----------------|--------------------------|
| POST   | `/tickets`      | Create a new ticket      |
| GET    | `/tickets`      | List all tickets         |
| GET    | `/tickets/{id}` | Get a ticket by id       |

## Running locally

```bash
./mvnw spring-boot:run
```

## Known gaps

This project is intentionally simple and has a few known gaps:

- No request validation (e.g. blank customer names/subjects are accepted)
- Weak error handling (unknown ticket ids don't return a proper 404)
- Limited test coverage (only a couple of happy-path unit tests)
- Outdated Spring Boot dependency (2.5.6)
- No API documentation (e.g. OpenAPI/Swagger)
