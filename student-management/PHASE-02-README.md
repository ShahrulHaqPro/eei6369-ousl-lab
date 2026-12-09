# Phase 02 - Student Management REST API

## Implemented
- Layered architecture: controller, service, repository, entity, DTOs and exception handling.
- Student CRUD REST endpoints.
- Request validation for student name and course.
- Consistent API error responses.
- Spring Boot Actuator health and info endpoints.
- PostgreSQL configuration through environment variables.
- Service unit tests using Mockito.

## API endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/students` | Create a student |
| GET | `/api/students` | List students |
| GET | `/api/students/{id}` | Get a student |
| PUT | `/api/students/{id}` | Update a student |
| DELETE | `/api/students/{id}` | Delete a student |
| GET | `/actuator/health` | Application and database health |
| GET | `/actuator/info` | Application information |

## Request body

```json
{
  "name": "Amal Perera",
  "course": "Software Engineering"
}
```

## Local database environment variables

PowerShell example (use your own local PostgreSQL password):

```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/ousl_db"
$env:DB_USER="postgres"
$env:DB_PASS="YOUR_LOCAL_POSTGRES_PASSWORD"
```

Do not commit real credentials. The application intentionally has no default database password.

## Build and test

From this directory:

```powershell
.\mvnw.cmd clean test
.\mvnw.cmd package
```

The REST API requires a reachable PostgreSQL database when the application is started. Local PostgreSQL setup is covered in the next database integration phase.

## Lab alignment note

This project currently uses Java 21 and Spring Boot 4.2.0 as selected by the student. The assessment brief specifies Java 17, while the professor's sample uses Spring Boot 3.2.3 and Java 17. Confirm the permitted versions with the lecturer before final submission.
