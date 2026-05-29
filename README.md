# Cinema Room REST Service

A Spring Boot REST API that models a 9×9 cinema room. Customers can browse available seats, purchase tickets (receiving a unique token), return tickets using their token, and managers can retrieve theatre statistics via a password-protected endpoint.

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 17 |
| Framework | Spring Boot 3 (spring-boot-starter-web, spring-boot-starter-actuator) |
| Build | Gradle |
| Testing | Hyperskill test framework |

## How to Run

```bash
./gradlew :Cinema_Room_REST_Service_with_Java-task:bootRun
```

The server starts on port **28852**.

## API Reference

| Method | URL | Auth | Description |
|--------|-----|------|-------------|
| GET | `/seats` | None | List all available seats with prices |
| POST | `/purchase` | None | Purchase a ticket for a seat |
| POST | `/return` | None | Return a purchased ticket by token |
| GET | `/stats` | `?password=super_secret` | Theatre statistics |

## Request / Response Examples

### GET /seats
```json
{
  "rows": 9,
  "columns": 9,
  "seats": [
    { "row": 1, "column": 1, "price": 10 },
    { "row": 1, "column": 2, "price": 10 },
    "...",
    { "row": 9, "column": 9, "price": 8 }
  ]
}
```

### POST /purchase
Request:
```json
{ "row": 3, "column": 4 }
```
Success (200):
```json
{
  "token": "e739267a-7031-4eed-a49c-65d8ac11f556",
  "ticket": { "row": 3, "column": 4, "price": 10 }
}
```
Already purchased (400):
```json
{ "error": "The ticket has been already purchased!" }
```
Out of bounds (400):
```json
{ "error": "The number of a row or a column is out of bounds!" }
```

### POST /return
Request:
```json
{ "token": "e739267a-7031-4eed-a49c-65d8ac11f556" }
```
Success (200):
```json
{ "ticket": { "row": 3, "column": 4, "price": 10 } }
```
Wrong token (400):
```json
{ "error": "Wrong token!" }
```

### GET /stats?password=super_secret
Success (200):
```json
{ "income": 30, "available": 78, "purchased": 3 }
```
Wrong/missing password (401):
```json
{ "error": "The password is wrong!" }
```

## Validation Rules

| Rule | Details |
|------|---------|
| Row range | 1–9 inclusive |
| Column range | 1–9 inclusive |
| Ticket price | Rows 1–4: $10 · Rows 5–9: $8 |
| Token reuse | A token is invalidated after a successful return |

## How to Run Tests

```bash
./gradlew :Cinema_Room_REST_Service_with_Java-task:test
```
