# Technical interview guide

## Two-minute presentation

This is a stateless Employee REST microservice implemented with Java 17 and Spring Boot 2.7. It separates the HTTP contract, business rules, and persistence into controller, service, and repository layers. Public models are DTOs, so the JPA entity is not exposed directly. All write operations are validated, batch creation is transactional, and updates preserve age/birth-date consistency.

The service uses Spring Security, BCrypt, environment-based credentials, structured logs with correlation IDs, uniform errors without stack traces, Actuator health checks, OpenAPI, automated tests, a non-root Docker image, and a GitHub Actions pipeline. H2 makes the assessment easy to run while Docker Compose demonstrates MySQL integration.

## Design decisions to explain

1. **Why Spring Boot 2.7.18?** It is the latest maintained 2.7 patch and exactly matches the requested framework generation.
2. **Why Java 17?** It is an LTS release requested by the assessment and is suitable for production services.
3. **Why DTOs?** They isolate the database schema, prevent over-posting, and centralize contract validation.
4. **Why transactional batch creation?** The client receives all-or-nothing behavior; invalid data never leaves a partially saved batch.
5. **Why optimistic locking?** `@Version` prevents silent lost updates when two requests modify the same row.
6. **Why Basic Auth?** It demonstrates Spring Security with a small, runnable assessment. In production, it must run behind TLS and should be replaced by OAuth 2.0/OIDC or JWT with an identity provider.
7. **Why is CSRF disabled?** The API is stateless and does not authenticate with browser cookies.
8. **Why not log every header?** Authorization, cookies, and tokens are sensitive. Only correlation ID and sanitized User-Agent are logged.

## Expected improvement path

- Add Flyway migrations and set Hibernate schema mode to `validate`.
- Replace local Basic Auth with an external OAuth 2.0 resource server.
- Add pagination to `GET /employees` for large datasets.
- Add Testcontainers for real MySQL integration tests.
- Add rate limiting, centralized telemetry, and Kubernetes/OpenShift manifests.
- Use soft delete if legal or audit requirements prohibit physical deletion.

## Demonstration order

1. Show the successful GitHub Actions run.
2. Start the service and open `/actuator/health`.
3. Open Swagger UI and authorize.
4. Create one employee and show `201` plus the generated timestamp.
5. Create a batch and show transactional behavior.
6. Search using part of a full name.
7. Send an invalid date/age pair and explain the `400` error contract.
8. Request a missing ID and show `404`.
9. Call without credentials and show `401`.
10. Run `mvn clean verify` and show the JaCoCo report.
