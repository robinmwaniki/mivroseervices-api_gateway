# Library Microservices with API Gateway

A multi-service library application built with Spring Boot and Spring Cloud. The repository combines an API Gateway, a Eureka discovery server, a book service, and a student service.

## Architecture

- **API Gateway** — provides a single HTTP entry point and routes requests to downstream services.
- **Eureka Server** — service registry for service registration and discovery.
- **Book Service** — REST API for book-related operations, backed by Spring Data JPA.
- **Student Service** — REST API for student-related operations; includes OpenFeign for service-to-service HTTP communication.

### Service topology

```mermaid
flowchart TD
    CLIENT[API clients] --> GW[API Gateway :8080]
    GW --> BOOK[Book Service :8083]
    GW --> STUDENT[Student Service :8082]
    BOOK --> EUREKA[Eureka Server :8761]
    STUDENT --> EUREKA
    BOOK --> BOOKDB[(library_books_db)]
    STUDENT --> STUDENTDB[(library_students_db)]
    STUDENT -.->|OpenFeign service calls| BOOK
```

## Technology stack

- Java 21
- Spring Boot
- Spring Cloud Gateway
- Spring Cloud Netflix Eureka
- Spring Cloud OpenFeign
- Spring Web / WebFlux gateway components
- Spring Data JPA
- PostgreSQL
- Maven

## Prerequisites

- JDK 21
- Maven (or the Maven Wrapper included in each service)
- PostgreSQL

## Getting started

Clone the repository:
```bash
git clone https://github.com/robinmwaniki/mivroseervices-api_gateway.git
cd mivroseervices-api_gateway
```

Each subdirectory is an independent Spring Boot application. Configure the database connection through environment variables before starting the book and student services. No database password is stored in the repository.

Recommended startup order:

1. Start `eureka-server`.
2. Start `book-service` and `student-service`.
3. Start `api-gateway`.

From each service directory, run:
```bash
./mvnw spring-boot:run
```

On Windows, use `mvnw.cmd spring-boot:run`.

## Build and test

Run the following in each service directory:
```bash
./mvnw clean verify
```

## Repository layout

```text
mivroseervices-api_gateway/
├── api-gateway/
├── eureka-server/
├── book-service/
└── student-service/
```

## Configuration and security

Service ports and Eureka URLs must match across the local environment. The book and student services read credentials from environment variables:

| Service | Variables | Local database |
| --- | --- | --- |
| Book service | `BOOK_DB_URL`, `BOOK_DB_USERNAME`, `BOOK_DB_PASSWORD` | `library_books_db` |
| Student service | `STUDENT_DB_URL`, `STUDENT_DB_USERNAME`, `STUDENT_DB_PASSWORD` | `library_students_db` |

Set these in your shell or IDE run configuration. Use unique local passwords and never commit credentials. The Eureka server is configured as a registry-only node and does not register itself or fetch a registry. Actuator exposure is limited to health and info endpoints.

## License

No license file is currently documented in this repository.

## Continuous integration

GitHub Actions verifies the API gateway, Eureka server, book service, and student service independently on Java 21 for pull requests and pushes to `master`. Each module runs its Maven Wrapper `clean verify` build; persistence-backed services use isolated PostgreSQL databases in CI.
