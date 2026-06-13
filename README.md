# Flight Ticket Booking API

A simple REST API for booking flight tickets, built with Spring Boot and Java 17.

---

## How to Run

**Prerequisites:** Java 17+, Maven 3.8+

```bash
# Clone the repo
git clone <your-repo-url>
cd flight-booking

# Run
./mvnw spring-boot:run

# Or build and run the jar
./mvnw clean package
java -jar target/flight-booking-0.0.1-SNAPSHOT.jar
```

The service starts on **http://localhost:8080**.

---

## API Endpoints

| Method   | Endpoint                                        | Description                        |
|----------|-------------------------------------------------|------------------------------------|
| `POST`   | `/flights`                                      | Register a new flight              |
| `GET`    | `/flights/{flightNumber}`                       | Get flight & seat availability     |
| `POST`   | `/flights/{flightNumber}/bookings`              | Book a seat                        |
| `DELETE` | `/flights/{flightNumber}/bookings/{bookingId}`  | Cancel a booking                   |

---

## Example Requests

### 1. Register a flight

```bash
curl -X POST http://localhost:8080/flights \
  -H "Content-Type: application/json" \
  -d '{"flightNumber": "AA100", "totalSeats": 3}'
```

**Response 201:**
```json
{
  "flightNumber": "AA100",
  "totalSeats": 3,
  "availableSeats": 3
}
```

---

### 2. Check seat availability

```bash
curl http://localhost:8080/flights/AA100
```

**Response 200:**
```json
{
  "flightNumber": "AA100",
  "totalSeats": 3,
  "availableSeats": 2
}
```

---

### 3. Book a seat

```bash
curl -X POST http://localhost:8080/flights/AA100/bookings \
  -H "Content-Type: application/json" \
  -d '{"passengerName": "Jane Doe", "passengerEmail": "jane@example.com"}'
```

**Response 201:**
```json
{
  "bookingId": "f47ac10b-58cc-4372-a567-0e02b2c3d479",
  "flightNumber": "AA100",
  "passengerName": "Jane Doe",
  "passengerEmail": "jane@example.com",
  "createdAt": "2024-01-15T10:30:00Z"
}
```

**Response 409** (no seats left):
```json
{
  "status": 409,
  "error": "Conflict",
  "message": "No seats available on flight: AA100"
}
```

---

### 4. Cancel a booking

```bash
curl -X DELETE http://localhost:8080/flights/AA100/bookings/f47ac10b-58cc-4372-a567-0e02b2c3d479
```

**Response 204** (no content — success)

---

## Status Codes Used

| Code | Meaning                           |
|------|-----------------------------------|
| 201  | Resource created successfully     |
| 204  | Deletion successful (no content)  |
| 400  | Validation error (bad request)    |
| 404  | Flight or booking not found       |
| 409  | Conflict (duplicate flight or full flight) |

---

## What I Would Improve With More Time

1. **Persistence** — swap the in-memory `ConcurrentHashMap` for a proper database (PostgreSQL + Spring Data JPA). Currently all data is lost on restart.

2. **Idempotent booking** — detect duplicate booking attempts for the same passenger + flight to avoid double-booking by the same person.

3. **Integration tests** — add `@SpringBootTest` + `MockMvc` tests covering the full HTTP layer, not just the service layer.

4. **Flight listing endpoint** — `GET /flights` with optional pagination so operators can inspect all registered flights.

5. **Booking confirmation** — emit an event or send an email (via an outbox pattern) when a booking is confirmed; currently the confirmation only lives in memory.

6. **Input sanitisation** — flight numbers should be validated against a pattern (e.g. `[A-Z]{2}\d{3,4}`) rather than just trimmed.

7. **OpenAPI / Swagger docs** — add `springdoc-openapi` for auto-generated interactive docs.

8. **Structured logging** — use MDC to attach `flightNumber` and `bookingId` to every log line for easier debugging.
