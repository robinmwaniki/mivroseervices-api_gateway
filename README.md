# Library Microservices with API Gateway

A multi-service library application built with Spring Boot and Spring Cloud. The repository combines an API Gateway, a Eureka discovery server, a book service, and a student service.

## Architecture

- **API Gateway** — provides a single HTTP entry point and routes requests to downstream services.
- **Eureka Server** — service registry for service registration and discovery.
- **Book Service** — REST API for book-related operations, backed by Spring Data JPA.
- **Student Service** — REST API for student-related operations; includes OpenFeign for service-to-service HTTP communication.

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

Each subdirectory is an independent Spring Boot application. Before starting, review the configuration in each service's `src/main/resources/application.yml` or `application.properties` and set database connection details and service URLs for your environment.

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

Service ports, database settings, and Eureka URLs must match across the local environment. Use local environment variables or untracked configuration for credentials. Do not deploy development settings or sample secrets to production.

## License

No license file is currently documented in this repository.