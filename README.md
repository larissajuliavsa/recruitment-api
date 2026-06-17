# Recruitment API

Recruitment API is a Spring Boot REST API for managing job candidates. It provides basic CRUD operations for candidate records, including contact information, technology stack, seniority level, favorite status, and resume metadata.

## Tech Stack

- Java 21
- Spring Boot 3.5.14
- Spring Web
- Spring Data JPA
- Spring Validation
- PostgreSQL
- Lombok
- Maven Wrapper

## Project Structure

```text
src/main/java/com/larissa/recruitment_api
├── RecruitmentApiApplication.java
├── controller
│   └── CandidateController.java
├── entity
│   └── Candidate.java
├── repository
│   └── CandidateRepository.java
└── service
    └── CandidateService.java
```

## Requirements

- Java 21 or newer
- PostgreSQL
- Maven is optional because the project includes the Maven Wrapper

## Database Configuration

The application is configured in `src/main/resources/application.yaml` to use a local PostgreSQL database:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/recruitment
    username: postgres
    password: 123456
```

Create the database before running the application:

```sql
CREATE DATABASE recruitment;
```

Hibernate is configured with `ddl-auto: update`, so the `candidates` table is created or updated automatically when the application starts.

## Running Locally

Start PostgreSQL, make sure the `recruitment` database exists, then run:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

By default, the API runs at:

```text
http://localhost:8080
```

The controller allows CORS requests from:

```text
http://localhost:5173
```

## Candidate Model

```json
{
  "id": 1,
  "name": "Jane Doe",
  "email": "jane.doe@example.com",
  "phone": "+1 555 0100",
  "state": "CA",
  "technology": "Java",
  "seniority": "Senior",
  "favorite": true,
  "resumeName": "jane-doe-resume.pdf",
  "resumeUrl": "https://example.com/resumes/jane-doe.pdf"
}
```

## API Endpoints

Base path:

```text
/candidates
```

| Method | Endpoint | Description |
| --- | --- | --- |
| `GET` | `/candidates` | List all candidates |
| `GET` | `/candidates/{id}` | Get a candidate by ID |
| `POST` | `/candidates` | Create a candidate |
| `PUT` | `/candidates/{id}` | Update a candidate |
| `DELETE` | `/candidates/{id}` | Delete a candidate |

### Create a Candidate

```bash
curl -X POST http://localhost:8080/candidates \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Jane Doe",
    "email": "jane.doe@example.com",
    "phone": "+1 555 0100",
    "state": "CA",
    "technology": "Java",
    "seniority": "Senior",
    "favorite": true,
    "resumeName": "jane-doe-resume.pdf",
    "resumeUrl": "https://example.com/resumes/jane-doe.pdf"
  }'
```

### List Candidates

```bash
curl http://localhost:8080/candidates
```

### Get a Candidate by ID

```bash
curl http://localhost:8080/candidates/1
```

### Update a Candidate

```bash
curl -X PUT http://localhost:8080/candidates/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Jane Doe",
    "email": "jane.updated@example.com",
    "phone": "+1 555 0101",
    "state": "NY",
    "technology": "Spring Boot",
    "seniority": "Senior",
    "favorite": false,
    "resumeName": "jane-doe-updated.pdf",
    "resumeUrl": "https://example.com/resumes/jane-doe-updated.pdf"
  }'
```

### Delete a Candidate

```bash
curl -X DELETE http://localhost:8080/candidates/1
```

## Running Tests

```bash
./mvnw test
```

On Windows:

```bash
mvnw.cmd test
```

## Notes

- Candidate persistence is handled by `CandidateRepository`, which extends `JpaRepository`.
- Business operations are centralized in `CandidateService`.
- Missing candidates currently use the default exception from `Optional.orElseThrow()`.
