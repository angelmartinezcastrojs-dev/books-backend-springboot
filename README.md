# Books Backend — Spring Boot

REST API foundation for a books application, built with Java and Spring Boot. The current codebase implements user registration with validation, duplicate checks, and BCrypt password hashing, and is designed to pair with the [Books frontend](https://github.com/angelmartinezcastrojs-dev/books-frontend-angular).

## Features

- User registration endpoint (`POST /api/v1/auth/register`).
- Bean Validation for username, email, and password length.
- Duplicate username/email detection with `409 Conflict` responses.
- BCrypt password hashing through Spring Security's `PasswordEncoder`.
- JPA persistence for users with unique username and email columns.
- Centralized error handling for validation, duplicate-user, and unexpected errors.
- CORS configuration for the Angular development origin `http://localhost:4200` on `/api/**`.
- PostgreSQL service definition in `docker-compose.yml`.

## Tech Stack

| Area | Technology |
| --- | --- |
| Language | Java 17 |
| Framework | Spring Boot 4.0.6 (Spring Web MVC, Spring Data JPA, Spring Security, Bean Validation) |
| Database | PostgreSQL (driver included); H2 dependency and console starter are also present |
| Build | Maven (wrapper included) |
| Utilities | Lombok |
| Local database | Docker Compose |

## Architecture

```text
src/main/java/com/angelmartinezcastrojs_dev/books_api/
├── config/                  # CORS and password-encoder configuration
├── exception/               # Global exception handling
└── modules/
    ├── auth/                # Controller, service, and registration DTO
    └── user/                # User entity and JPA repository
```

Requests flow from the controller to the service layer, which validates uniqueness and hashes the password before persisting the user through Spring Data JPA.

## Getting Started

### Prerequisites

- JDK 17 or newer
- Docker with Docker Compose (for the local PostgreSQL database), or your own PostgreSQL instance

### Configuration

The application reads its datasource from `src/main/resources/application.properties`. For any non-local environment, override the datasource with environment variables instead of committing real credentials:

```bash
export SPRING_DATASOURCE_URL="jdbc:postgresql://localhost:5432/<database>"
export SPRING_DATASOURCE_USERNAME="<database-user>"
export SPRING_DATASOURCE_PASSWORD="<database-password>"
```

Hibernate is configured with `ddl-auto=update`, so the `users` table is created/updated automatically in development.

### Run Locally

Start the PostgreSQL container (the Compose file only defines the database service, not the API):

```bash
docker compose up -d
```

Then run the API with the Maven wrapper:

```bash
./mvnw spring-boot:run
```

On Windows, use `mvnw.cmd spring-boot:run`. The API listens on Spring Boot's default port, `8080`, unless configured otherwise.

## API Endpoints

| Method | Path | Description | Success |
| --- | --- | --- | --- |
| `POST` | `/api/v1/auth/register` | Register a new user | `201 Created` (plain-text message) |

### Example Request

```bash
curl -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "reader01",
    "email": "reader@example.com",
    "password": "<password>"
  }'
```

Validation rules from `RegisterRequest`:

- `username`: required, 3–50 characters.
- `email`: required, must be a valid email address.
- `password`: required, at least 6 characters.

Invalid payloads return `400 Bad Request` with a field-to-message map; an already-used username or email returns `409 Conflict`.

## Authentication and Database

Passwords are stored only as BCrypt hashes. There is currently no login endpoint, token issuance, or role-based authorization filter chain in the code; the `users` table includes a `role` column that defaults to `USER`.

The user entity is stored in PostgreSQL through Spring Data JPA (`JpaRepository`), with generated IDs and unique constraints on `username` and `email`.

## Testing

```bash
./mvnw test
```

The current test suite contains a single Spring Boot context-load test (`BooksApiApplicationTests`); controller, service, and repository behavior are not yet covered by automated tests, and no coverage is measured.

## Project Status

This backend is an early-stage foundation: registration and persistence are in place, while book catalog endpoints, login, and authorization are not yet implemented in this repository. The companion frontend already expects book endpoints, so aligning that API surface is the natural next step.

## Related Project

- Frontend: [books-frontend-angular](https://github.com/angelmartinezcastrojs-dev/books-frontend-angular)

## Author

**Angel Josué Martínez Castro**

- GitHub: [angelmartinezcastrojs-dev](https://github.com/angelmartinezcastrojs-dev)
- LinkedIn: [Angel Josué Martínez Castro](https://www.linkedin.com/in/angel-josu%C3%A9-mart%C3%ADnez-castro-3804121a9/)
