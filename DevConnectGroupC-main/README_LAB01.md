# DevConnect Group C — Lab 01

## Scope
Completed the Developer and Project API layers for Lab 01: CRUD endpoints, skill search, projects by developer ID, DTO-based request/response boundaries, service mapping and JPA repository queries.

## Run locally
1. Install Java 17+ and PostgreSQL.
2. Create a PostgreSQL database and user, then configure `spring.datasource.*` in `src/main/resources/application.properties` (prefer environment variables; do not commit real credentials).
3. Run `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`).
4. Base URL: `http://localhost:8080`.

## Developer endpoints
- `GET /api/v1/developers?page=0&size=20&sort=name&order=asc`
- `GET /api/v1/developers/{id}`
- `GET /api/v1/developers/search?skill=Java`
- `POST /api/v1/developers`
- `PUT /api/v1/developers/{id}`
- `PATCH /api/v1/developers/{id}`

## Project endpoints
- `GET /api/v1/projects`
- `GET /api/v1/projects/{projectId}`
- `GET /api/v1/projects/search?skill=Java`
- `GET /api/v1/projects/developer/{developerId}`
- `POST /api/v1/projects`
- `PUT /api/v1/projects/{projectId}`
- `PATCH /api/v1/projects/{projectId}`

## Request examples
Developer create:
```json
{"name":"Asha Rao","email":"asha@example.com","phoneNumber":"+91-9876543210","bio":"Backend developer","yearsOfExperience":2,"githubUrl":"https://github.com/asha","linkedInUrl":"https://linkedin.com/in/asha","skills":["Java","Spring Boot"]}
```
Project create:
```json
{"projectTitle":"Task Manager","projectDescription":"A task tracking API","skills":["Java","Spring Boot"],"projectOwnerId":1,"gitHubUrl":"https://github.com/asha/task-manager"}
```

PATCH semantics: omitted properties are unchanged. Explicit `null` clears nullable scalar properties and clears collection properties; setting null on non-null database columns may be rejected by the database. Unknown properties are rejected.

## Verification
The source was inspected and implementation files were added. Maven compilation could not be completed in this environment because the Maven wrapper could not download Maven from Maven Central. Run the wrapper locally and test every endpoint with Postman before submission. Update this section with the actual checks you perform.
