
# Chess Tournament Manager

A Java-based chess tournament management system
designed to organize tournaments, manage players,
generate pairings, record results, and maintain
accurate standings.

## Project Status

In development — Winter Break 2026–2027

## Overview

The goal of this project is to build a reliable,
testable, and maintainable chess tournament
management application.

It begins as a Java domain model and gradually
evolves into a production-style backend using
Spring Boot, PostgreSQL, and modern software
engineering practices.

## Planned Features

### Tournament Management
- Register players and create tournaments
- Manage rounds and chess matches
- Track tournament lifecycle and results
- Calculate scores and standings

### Pairing Systems
- Simplified Swiss-system pairing
- Round-robin pairing
- Prevent repeat pairings where possible
- Handle byes fairly

### Backend API
- REST endpoints for players and tournaments
- Request validation and structured errors
- DTOs and layered architecture
- Pagination and filtering
- OpenAPI documentation

### Database
- PostgreSQL persistence
- JPA and Hibernate
- Flyway schema migrations
- Database transactions and indexing
- Optimistic locking and idempotency

### Security and Reliability
- Organizer and player authentication
- Role-based authorization
- JWT-based security
- Concurrency and integration tests
- Health checks, logging, and metrics

### Deployment
- Docker and Docker Compose
- GitHub Actions CI
- API deployment
- Load testing using k6
- Kubernetes fundamentals

### Additional Features
- Live standings using server-sent events
- JavaFX desktop client
- Tournament reporting and documentation

## Planned Technology Stack

- Java 21
- Apache Maven
- Spring Boot
- PostgreSQL
- Spring Data JPA / Hibernate
- Flyway
- Spring Security
- JUnit 5
- Testcontainers
- Docker
- GitHub Actions
- JavaFX

Dependencies will be introduced progressively.

## Getting Started

### Prerequisites

- Java Development Kit 21
- Apache Maven 3

Check your installation:

```bash
java -version
javac -version
mvn -version
```

The initial Java project structure and Maven
configuration will be added during development.

## Development Roadmap

- [ ] Initial Java Hello World
- [ ] Maven project configuration
- [ ] Player, Tournament, Round, Match classes
- [ ] Generic in-memory repository
- [ ] Swiss and round-robin pairing
- [ ] JUnit tests
- [ ] SOLID and design patterns
- [ ] Concurrency correctness
- [ ] Spring Boot REST API
- [ ] PostgreSQL and JPA
- [ ] Authentication and authorization
- [ ] Docker Compose setup
- [ ] GitHub Actions CI
- [ ] Monitoring and API documentation
- [ ] Deployment and load testing
- [ ] Live standings
- [ ] JavaFX client
- [ ] Final documentation and v1.0 release

## Engineering Goals

This project emphasizes:

1. Object-oriented design and SOLID principles.
2. Clean architecture and separation of concerns.
3. Correct tournament and pairing algorithms.
4. Robust testing and concurrency handling.
5. Database integrity and reliable transactions.
6. Secure API development.
7. Performance measurement and optimization.
8. Professional Git workflows and documentation.

## Important Note

The Swiss pairing implementation is intended to
be a simplified educational pairing system,
not an officially FIDE-certified pairing engine.

## Author

Amey Sirdeshpande

