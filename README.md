# TaskFlow — Task Manager REST API

A beginner-friendly backend project built with **Java 17, Spring Boot, Spring Data JPA, REST, and H2**. Create, view, update, filter, and delete tasks using HTTP requests.


## Features
- REST API CRUD for tasks
- Filter tasks by status (`PENDING`, `IN_PROGRESS`, `COMPLETED`)
- Update status separately with PATCH
- Request validation (title required; length limits)
- Consistent error responses for missing tasks and validation errors
- Automatically recorded creation/update timestamps
- In-memory H2 database (no separate database setup required)

## Tech stack
- Java 17+
- Spring Boot 3.4.5
- Spring Web
- Spring Data JPA / Hibernate
- H2 Database
- Maven

## Run locally
1. Install Java 17 or later and Maven.
2. Clone this repository and enter its folder:
   ```bash
   git clone https://github.com/YOUR-USERNAME/taskflow-springboot.git
   cd taskflow-springboot
   ```
3. Start the app:
   ```bash
   mvn spring-boot:run
   ```
4. API base URL: `http://localhost:8080/api/tasks`

The H2 database is in-memory; data resets whenever the application restarts. H2 console is enabled at `http://localhost:8080/h2-console` with JDBC URL `jdbc:h2:mem:taskflowdb`, username `sa`, and an empty password.


## API endpoints
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/tasks` | Get all tasks |
| GET | `/api/tasks?status=PENDING` | Filter by status |
| GET | `/api/tasks/{id}` | Get one task |
| POST | `/api/tasks` | Create task |
| PUT | `/api/tasks/{id}` | Replace task details |
| PATCH | `/api/tasks/{id}/status` | Change task status |
| DELETE | `/api/tasks/{id}` | Delete task |

### Create task example
`POST http://localhost:8080/api/tasks`

```json
{
  "title": "Learn Spring Boot",
  "description": "Build my first REST API",
  "status": "PENDING"
}
```

### Change task status
`PATCH http://localhost:8080/api/tasks/1/status`

```json
{ "status": "COMPLETED" }
```

### Sample response
```json
{
  "id": 1,
  "title": "Learn Spring Boot",
  "description": "Build my first REST API",
  "status": "PENDING",
  "createdAt": "2025-01-01T10:00:00",
  "updatedAt": "2025-01-01T10:00:00"
}
```

### Try with curl
```bash
# Create a task
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Learn REST APIs","description":"Practice CRUD endpoints"}'

# List all tasks
curl http://localhost:8080/api/tasks

# Filter by status
curl http://localhost:8080/api/tasks?status=COMPLETED

# Update status (replace 1 with the task id returned by create)
curl -X PATCH http://localhost:8080/api/tasks/1/status \
  -H "Content-Type: application/json" \
  -d '{"status":"COMPLETED"}'

# Delete task
curl -X DELETE http://localhost:8080/api/tasks/1
```

## Project structure
```text
src/main/java/com/example/taskflow
├── TaskFlowApplication.java
├── controller/       # REST endpoints
├── dto/              # Request models and validation
├── exception/        # Custom exceptions and error handler
├── model/            # JPA entity and enum
├── repository/        # Data access layer
└── service/           # Business logic
```

## Run tests
```bash
mvn test
```

## Future improvements
- Add pagination and sorting
- Add a persistent database such as PostgreSQL
- Add Swagger / OpenAPI documentation
- Add authentication and user-specific tasks

## GitHub upload
Create a public GitHub repository named `taskflow-springboot`, then from this project folder run:
```bash
git init
git add .
git commit -m "Initial commit: TaskFlow Spring Boot REST API"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/taskflow-springboot.git
git push -u origin main
```

## Browser dashboard

TaskFlow includes a browser-based dashboard served by Spring Boot static resources. Run the app, then open:

- Dashboard: http://localhost:8080/
- Swagger UI: http://localhost:8080/swagger-ui/index.html
- REST API: http://localhost:8080/api/tasks

The dashboard supports creating, editing, deleting, searching, filtering, and changing task status. It uses the same REST API and database as Swagger. The UI is built with HTML, CSS, and vanilla JavaScript; no separate frontend server is needed.


## Swagger / OpenAPI

The project includes Springdoc OpenAPI UI. Swagger is available at `/swagger-ui/index.html` and the OpenAPI JSON at `/v3/api-docs`.
