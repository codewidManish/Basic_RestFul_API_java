# Student Management API

A Spring Boot REST API for managing student records with full CRUD operations, MySQL 8.0 persistence, bean validation, and centralized exception handling.

## Features

- Full CRUD (Create, Read, Update, Partial Update, Delete) for student records
- Layered architecture: Controller → Service → Repository
- MySQL 8.0 persistence via Spring Data JPA
- Request validation using Bean Validation (`@NotBlank`, `@Email`)
- Centralized error handling via `@RestControllerAdvice`
- Consistent JSON error response format
- Integration tests with MockMvc and an in-memory H2 database

## Tech Stack

- Java 17
- Spring Boot (Web, Data JPA, Validation)
- MySQL 8.0
- Lombok
- JUnit 5 / MockMvc
- H2 (test scope)
- Maven

## Project Structure

```
src/main/java/test/pay/
├── controller/       # REST endpoints
├── service/          # Business logic
├── repository/       # Data access (Spring Data JPA)
├── model/            # JPA entities
├── exception/         # Custom exceptions + GlobalExceptionHandler
└── PayApplication.java
```

## Getting Started

### Prerequisites

- Java 17+
- Maven (or use the included `./mvnw` wrapper)
- MySQL 8.0 running locally

### Configuration

Set your database credentials as environment variables (do not hardcode them):

```
DB_USERNAME=root
DB_PASSWORD=your_password
```

Or update `src/main/resources/application.properties` directly for local development.

### Run the application

```bash
./mvnw spring-boot:run
```

The API will start on `http://localhost:8080`. The database `pay_db` is created automatically on first run.

### Run tests

```bash
./mvnw test
```

Tests run against an in-memory H2 database, so no MySQL instance is required for testing.

## API Endpoints

| Method | Endpoint        | Description                     |
|--------|-----------------|----------------------------------|
| POST   | `/students`     | Create a new student            |
| GET    | `/students`     | Get all students                |
| GET    | `/students/{id}`| Get a student by ID             |
| PUT    | `/students/{id}`| Fully update a student          |
| PATCH  | `/students/{id}`| Partially update a student      |
| DELETE | `/students/{id}`| Delete a student                |

### Sample request (Create)

```json
POST /students
{
  "name": "Manish Kumar",
  "email": "manish@example.com"
}
```

### Sample error response

```json
{
  "timestamp": "2026-07-18T16:55:46.220",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "path": "/students",
  "details": [
    "Email must be a valid email address"
  ]
}
```

## License

This project is for learning/portfolio purposes.
