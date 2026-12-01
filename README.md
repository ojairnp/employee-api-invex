# Employee API

Secure and resilient REST microservice for employee management. It was built with Java 17 and Spring Boot 2.7.18 as a Senior Java backend technical assessment.

## Features

- Complete employee CRUD and partial-name search
- Single or batch creation (up to 100 employees per request)
- Bean Validation plus age/birth-date consistency validation
- Uniform HTTP errors and custom exceptions
- Case-insensitive full-name search
- Optimistic locking with JPA `@Version`
- HTTP Basic authentication with BCrypt and environment-based credentials
- OpenAPI/Swagger documentation
- Correlation ID and safe request logging (authorization data is never logged)
- Actuator health and metrics endpoints
- Unit, MVC/security, and JPA integration tests
- H2 zero-setup local profile and MySQL container profile
- Docker multi-stage image, Docker Compose, GitHub Actions, JaCoCo, and Dependabot
- Postman collection

## Architecture

```mermaid
flowchart TD
    Client --> Security[Spring Security]
    Security --> Controller[REST Controller]
    Controller --> Service[Application Service]
    Service --> Repository[Spring Data JPA]
    Repository --> Database[(H2 or MySQL)]
    Controller --> Errors[Global Error Handler]
    Request[HTTP Request] --> Logging[Correlation and Safe Logging]
```

The project uses a layered microservice structure. Controllers own the HTTP contract, the service owns transactional business rules, the repository owns persistence, and DTOs keep the entity model out of the public API.

## Requirements

- Java 17
- Maven 3.8 or later
- Docker and Docker Compose (optional)

## Quick start with H2

```bash
mvn clean spring-boot:run
```

The default development credentials are:

- Username: `apiuser`
- Password: `change-me`

Override them outside local development:

```bash
export API_USERNAME=my-user
export API_PASSWORD='a-long-random-secret'
mvn spring-boot:run
```

The in-memory database is recreated when the process stops.

## Run with MySQL and Docker

Change the example passwords in `docker-compose.yml`, then run:

```bash
docker compose up --build
```

The API is available at `http://localhost:8080`.

## API contract

| Method | Path | Expected result |
|---|---|---|
| `GET` | `/employees` | `200 OK`, all employees |
| `GET` | `/employees/{id}` | `200 OK` or `404 Not Found` |
| `POST` | `/employees` | `201 Created`, one or many employees |
| `PUT` | `/employees/{id}` | `200 OK`, all supplied fields updated |
| `DELETE` | `/employees/{id}` | `204 No Content` |
| `GET` | `/employees/search?name={name}` | `200 OK`, partial full-name matches |

Swagger UI: `http://localhost:8080/swagger-ui.html`

OpenAPI JSON: `http://localhost:8080/v3/api-docs`

Health check: `http://localhost:8080/actuator/health`

### Create one employee

The date format is `dd-MM-yyyy`. `age` must match `birthDate`.

```bash
curl --user apiuser:change-me \
  --header 'Content-Type: application/json' \
  --header 'X-Correlation-ID: demo-001' \
  --data '{
    "firstName": "Ana",
    "middleName": "Sofia",
    "paternalLastName": "Lopez",
    "maternalLastName": "Diaz",
    "age": 30,
    "sex": "FEMALE",
    "birthDate": "01-12-1996",
    "position": "Backend Developer",
    "active": true
  }' \
  http://localhost:8080/employees
```

### Create multiple employees

Send an array to the same endpoint. The operation is transactional: an invalid element rejects the complete batch.

```json
[
  {
    "firstName": "Ana",
    "paternalLastName": "Lopez",
    "age": 30,
    "sex": "FEMALE",
    "birthDate": "01-12-1996",
    "position": "Backend Developer"
  },
  {
    "firstName": "Luis",
    "paternalLastName": "Perez",
    "age": 35,
    "sex": "MALE",
    "birthDate": "01-12-1991",
    "position": "DevOps Engineer"
  }
]
```

Supported `sex` values: `FEMALE`, `MALE`, `NON_BINARY`, `PREFER_NOT_TO_SAY`.

### Error response

```json
{
  "timestamp": "2026-12-01T10:30:00-05:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Request validation failed",
  "path": "/employees",
  "violations": {
    "firstName": "must not be blank"
  }
}
```

## Tests and quality report

```bash
mvn clean verify
```

Reports are generated in:

- `target/surefire-reports`
- `target/site/jacoco/index.html`

## Configuration

| Variable | Default | Purpose |
|---|---|---|
| `SERVER_PORT` | `8080` | HTTP port |
| `DB_URL` | H2 in memory | JDBC URL |
| `DB_USERNAME` | `sa` | Database username |
| `DB_PASSWORD` | empty | Database password |
| `DB_DRIVER` | H2 driver | JDBC driver |
| `DDL_AUTO` | `update` | Hibernate schema strategy |
| `API_USERNAME` | `apiuser` | API Basic Auth username |
| `API_PASSWORD` | `change-me` | API Basic Auth password |

For production, use managed secrets, HTTPS, schema migrations such as Flyway, and an external identity provider with OAuth 2.0/OIDC instead of the local Basic Auth user.

## DevSecOps decisions

- The runtime container is non-root and based on a JRE-only image.
- Passwords are injected through environment variables and `.env` is ignored.
- Logs exclude credentials, tokens, and request bodies.
- Error responses never expose stack traces.
- CI runs tests and publishes test/coverage artifacts.
- Dependabot tracks Maven and GitHub Actions dependencies.
- The API is stateless; CSRF is disabled because browser cookie sessions are not used.

## Repository workflow

- `main`: stable interview-ready version
- `develop`: integration branch
- `feature/*`: isolated changes merged through pull requests

Suggested first release tag: `v1.0.0`.

## Postman

Import `postman/Employee-API.postman_collection.json`. Collection variables already point to `localhost:8080` and use the development credentials.

## Author

Oscar Naranjo
