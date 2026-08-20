# Customer Service Ticket API

A minimal Spring Boot REST API for managing customer support tickets.

## Tech stack

- Java 11
- Spring Boot 2.5.6
- Spring Web MVC via `spring-boot-starter-web`
- Apache Maven
- OpenAPI 3 and Swagger UI via `springdoc-openapi-ui` 1.6.15
- JUnit 5 and Spring Boot Test
- In-memory ticket storage using `ConcurrentHashMap`
- Spring Boot Maven plugin for executable JAR packaging
- No database or ORM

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

## API documentation

Start the application locally, then open the interactive Swagger UI at
`http://localhost:8080/swagger-ui.html`. The generated OpenAPI document is also
available at `http://localhost:8080/v3/api-docs`.

The OpenAPI contract documents all `/tickets` endpoints, including request and
response fields, examples, malformed-request responses, and the current
behavior that request fields are optional and unknown ticket IDs return a
`200` response with an empty body.

## Known gaps

This project is intentionally simple and has a few known gaps:

- No request validation (e.g. blank customer names/subjects are accepted)
- Weak error handling (unknown ticket ids don't return a proper 404)
- Limited test coverage (only a couple of happy-path unit tests)
- Outdated Spring Boot dependency (2.5.6)
