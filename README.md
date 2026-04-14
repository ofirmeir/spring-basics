# spring-basics

Small Spring Boot example demonstrating a payment controller with multiple payment services.

## Overview

- Spring Boot application (Java 17).
- Controller: `PaymentController` — POST `/v1/api/pay`.
- Services:
  - `BitPaymentServiceImpl` (bean name `bit`) — validates amount > 0 and returns success message.
  - `CreditCardPaymentServiceImpl` (bean name `credit-card`).
- DTOs:
  - `PaymentRequestDTO` (amount, mode, sender, receiver).
  - `PaymentResponseDTO` (message).
  - `ErrorResponse` (status, error, message) used for JSON errors.

## Error handling

- Business validation failures (e.g. negative amount) and unsupported mode produce HTTP 422 Unprocessable Entity with JSON:

```
{
  "status": 422,
  "error": "Unprocessable Entity",
  "message": "<error message>"
}
```

## Running the app

Using the included Maven wrapper (Windows PowerShell):

```powershell
.\mvnw.cmd spring-boot:run
```

The server listens on port 8080 by default (see `src/main/resources/application.properties`).

Example request:
POST http://localhost:8080/v1/api/pay
Content-Type: application/json
Body:
```
{
  "amount": 100,
  "mode": "bit",
  "sender": "Alice",
  "receiver": "Bob"
}
```

## Tests

Run tests with:

```powershell
.\mvnw.cmd test
```

This project includes:
- Unit test for `BitPaymentServiceImpl`.
- `@WebMvcTest` tests for `PaymentController` that mock the `bit` bean and assert valid and error flows.

## Notes

- This project uses Lombok. Ensure your IDE has Lombok support enabled if you open the project locally.

