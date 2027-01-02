# Chess Tournament Manager

A Java-based chess tournament management system designed to support player registration, tournament organization, automated pairings, match result management and live standings.

The project is being developed incrementally with an emphasis on object-oriented design, software engineering best practices, automated testing and backend development.

## Current Status

**Phase 1: Core Domain Models and In-Memory Storage**

- Seven production Java components implemented.
- 62 automated unit tests passing.
- Java 21 and Maven build verified.
- Feature-based Git workflow with pull requests.

## Features Implemented

### Player Management
- Player registration details, including ID, name and rating.
- Immutable player identity.
- Validated rating updates.
- Consistent equality and hashing.

### Tournament Management
- Tournament creation and configuration.
- Player registration and removal.
- Duplicate player prevention.
- Configurable number of rounds.
- Protected internal player collections.

### Match Management
- White and black player assignments.
- Prevention of self-pairing.
- Type-safe match results using enums.
- Support for wins, draws, forfeits and pending results.

### Round Management
- Match registration and removal.
- Duplicate match prevention.
- Immutable round numbers.
- Protected internal match collections.

### Pairing Abstraction
- Common PairingStrategy interface.
- Foundation for interchangeable pairing algorithms.

### Generic Repository
- In-memory storage using HashMap.
- Generic, reusable CRUD operations.
- Entity existence checks and counting.
- Input validation and duplicate ID prevention.
- Unmodifiable collection snapshots.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Core application development |
| Apache Maven | Build and dependency management |
| JUnit 5 | Automated unit testing |
| Maven Surefire | Test execution |
| Git and GitHub | Version control and collaboration |

## Project Structure

```text
chess-tournament-manager/
├── src/
│   ├── main/
│   │   └── java/com/amey/chess/
│   │       ├── model/
│   │       │   ├── Player.java
│   │       │   ├── Tournament.java
│   │       │   ├── Match.java
│   │       │   ├── MatchResult.java
│   │       │   └── Round.java
│   │       ├── strategy/
│   │       │   └── PairingStrategy.java
│   │       └── repository/
│   │           └── Repository.java
│   └── test/
│       └── java/com/amey/chess/
│           └── Day1Test.java
├── pom.xml
├── .gitignore
└── README.md
```

## Software Engineering Principles

- Encapsulation and protection of internal state.
- Composition and interface-based design.
- Generics and compile-time type safety.
- Immutable entity identities.
- Defensive collection snapshots.
- Consistent equals() and hashCode() contracts.
- Input validation and exception handling.
- Separation of domain models, pairing strategies and storage.

## Getting Started

### Prerequisites

- JDK 21
- Apache Maven
- Git

### Clone the Repository

