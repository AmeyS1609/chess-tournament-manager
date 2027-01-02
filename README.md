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

```bash
git clone https://github.com/AmeyS1609/chess-tournament-manager.git
cd chess-tournament-manager
```

### Compile

```bash
mvn clean compile
```

### Run Automated Tests

```bash
mvn clean test
```

### Build the JAR

```bash
mvn clean package
```

The generated build artifacts are available in the target directory.

The project currently provides foundational domain classes and does not yet include an executable application or REST API.

## Automated Testing

| Test Class | Tests Passed |
|---|---:|
| PlayerTest | 9 |
| TournamentTest | 13 |
| MatchTest | 11 |
| MatchResultTest | 1 |
| RoundTest | 10 |
| RepositoryTest | 17 |
| PairingStrategyTest | 1 |
| **Total** | **62** |

Latest verified test results:

```text
Tests run: 62
Failures: 0
Errors: 0
Skipped: 0

BUILD SUCCESS
```

The test suite verifies constructor validation, equality and hashing, collection protection, duplicate prevention, repository operations, result management and state preservation after invalid operations.

Detailed test reports are generated in target/surefire-reports/.

## Development Roadmap

### Phase 1 — Core Foundation
- [x] Player domain model
- [x] Tournament domain model
- [x] Round and Match domain models
- [x] Type-safe match results
- [x] PairingStrategy interface
- [x] Generic in-memory repository
- [x] Automated unit testing

### Phase 2 — Tournament Engine
- [ ] Swiss pairing algorithm
- [ ] Round-robin pairing algorithm
- [ ] Bye allocation
- [ ] Rematch prevention
- [ ] Automatic standings calculation
- [ ] Observer and State design patterns
- [ ] Tournament lifecycle management
- [ ] Round configuration validation against completed rounds
- [ ] Thread-safe result submission

### Phase 3 — Backend Development
- [ ] Spring Boot REST API
- [ ] PostgreSQL integration
- [ ] Spring Data JPA
- [ ] Flyway database migrations
- [ ] Transaction management
- [ ] Optimistic locking and idempotency
- [ ] Authentication and authorization
- [ ] JWT-based security

### Phase 4 — Production Engineering
- [ ] Docker and Docker Compose
- [ ] Integration and property-based testing
- [ ] GitHub Actions CI/CD
- [ ] Code coverage reporting
- [ ] API documentation
- [ ] Logging and application metrics
- [ ] Pagination and database optimization
- [ ] Cloud deployment and load testing
- [ ] Live standings through Server-Sent Events
- [ ] Kubernetes deployment
- [ ] JavaFX interface
- [ ] Real-world tournament testing

## Development Workflow

The project follows a feature-based Git workflow:

1. Create a dedicated feature branch.
2. Implement and validate changes.
3. Make descriptive commits.
4. Open and review a pull request.
5. Merge verified changes into main.
6. Remove completed feature branches.

## Known Development Limitations

- Repository data is currently stored in memory and is not persistent.
- Concrete pairing algorithms are not yet implemented.
- Tournament lifecycle and concurrency rules remain under development.
- The current test suite is consolidated into one source file. Maven executes all tests successfully, while VS Code test discovery and execution require further configuration.
- Code coverage has not yet been measured.

## Author

**Amey Sirdeshpande**

Computer Science — San José State University

GitHub: https://github.com/AmeyS1609