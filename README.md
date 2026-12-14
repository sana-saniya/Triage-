# Case Triage Service

A Spring Boot REST API for triaging support cases by analyzing case subject and description text to determine sentiment and priority score.

## Tech Stack

- **Java**: 22
- **Framework**: Spring Boot 4.1.2 (`spring-boot-starter-webmvc`)
- **Build Tool**: Maven (via included Maven Wrapper)

## Project Structure

```text
src/
├── main/
│   ├── java/com/example/triage/
│   │   ├── TriageApplication.java        # Application entry point
│   │   ├── controller/
│   │   │   └── TriageController.java     # REST controller exposing /api/triage
│   │   ├── dto/
│   │   │   ├── TriageRequest.java        # Incoming case payload
│   │   │   └── TriageResponse.java       # Triage result payload
│   │   └── service/
│   │       └── TriageService.java        # Keyword-based sentiment & scoring logic
│   └── resources/
│       └── application.properties        # Spring application configuration
└── test/
    └── java/com/example/triage/
        └── TriageApplicationTests.java   # Application context test
```

## Getting Started

### Prerequisites

- JDK 22

### Run the Application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On macOS / Linux:

```bash
./mvnw spring-boot:run
```

The server starts on port `8080` by default.

### Run Tests

On Windows:

```powershell
.\mvnw.cmd test
```

On macOS / Linux:

```bash
./mvnw test
```

## API Reference

### Triage a Case

- **Endpoint**: `POST /api/triage`
- **Content-Type**: `application/json`

#### Request Body

```json
{
  "caseId": "5001",
  "subject": "Production outage",
  "description": "The checkout service is down and returning an error."
}
```

#### Response Body

```json
{
  "caseId": "5001",
  "sentiment": "URGENT",
  "priorityScore": 100,
  "summary": "Java Engine Triage: Classified as URGENT with priority score 100/100."
}
```

## Triage Scoring Rules

`TriageService` evaluates the combined lowercase `subject` and `description`:

- **Base score**: `30`, default sentiment: `NEUTRAL`
- **Urgent terms** (`urgent`, `down`, `outage`, `broken`, `critical`, `fail`, `error`, `security`):
  - If one or more match, sentiment becomes `URGENT` and `+25` is added per matched term.
- **Positive terms** (`thank`, `great`, `resolved`, `good`, `happy`, `awesome`):
  - If no urgent terms match and one or more positive terms match, sentiment becomes `POSITIVE` and `10` is subtracted.
- **Score bounds**: Clamped between `1` and `100`.
