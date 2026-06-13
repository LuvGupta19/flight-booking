# Git Commit Messages (for Step 1 — AI prompt log)

Use these as your commit messages so the evaluator can trace exactly what you prompted.

---

## Commit 1 — Initial project scaffold

```
AI Prompt: "Create a Spring Boot 3 + Java 17 Maven project for a flight ticket booking REST API.
Requirements:
- In-memory storage only (ConcurrentHashMap), no database
- No auth, no search, no distributed concerns
- Endpoints: POST /flights (register), POST /flights/{flightNumber}/bookings (book seat), DELETE /flights/{flightNumber}/bookings/{bookingId} (cancel)
- No overbooking: use AtomicInteger with compareAndSet for thread-safe seat reservation
- Custom exceptions with a @RestControllerAdvice global handler
- Bean Validation (@Valid) on request DTOs
- Separate model, dto, service, controller, exception packages
- Unit tests for the service layer covering: create flight, duplicate flight, book seat, no-overbooking, cancel booking"
```

---

## Commit 2 — README and documentation

```
AI Prompt: "Write a README.md for the flight booking Spring Boot project including:
- How to run with Maven
- All API endpoints in a table
- curl example requests for each endpoint with sample responses and status codes
- A 'What I would improve with more time' section covering: persistence, idempotency, integration tests,
  flight listing, booking events, input validation patterns, OpenAPI docs, structured logging"
```

---

## Commit 3 (Step 2 — Manual improvements)

Write your own message here, e.g.:

```
Manual improvements over AI-generated code:

- Normalised flight number to uppercase in createFlight() and getFlight() — AI generated
  case-sensitive lookups that would silently treat "aa100" and "AA100" as different flights.

- Replaced raw Map return from getBookings() usage in controller layer — AI exposed the
  internal mutable map directly; added proper encapsulation.

- Added @NotBlank trim handling note — AI used @NotBlank but did not strip leading/trailing
  spaces before storage, meaning " AA100 " would be stored with whitespace.

Major issues in generated code that needed attention:
- No normalisation of flight number case (fixed above)
- Tests used fixed strings but didn't account for the uppercase normalisation
- README curl examples used lowercase flight numbers which would 404 against stored uppercase keys
```
