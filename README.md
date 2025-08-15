# Task Management REST API (Spring Boot)

A clean sample project demonstrating:
- REST controllers and proper HTTP methods
- Data persistence with Spring Data JPA (H2 in-memory)
- Validation with Jakarta Bean Validation
- Centralized error handling
- Unit and integration tests
- REST API best practices (pagination, filtering, proper status codes)

## Requirements
- Java 17+
- Maven 3.8+

## Run
```bash
mvn spring-boot:run
```
App runs on `http://localhost:8080`  
H2 console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:tasksdb`)

## API Quick Start
Create a task:
```bash
curl -X POST http://localhost:8080/api/tasks  -H 'Content-Type: application/json'  -d '{"title":"Write docs","description":"Draft README","status":"TODO","priority":"HIGH"}'
```
List tasks:
```bash
curl "http://localhost:8080/api/tasks?page=0&size=5&sort=createdAt,desc"
```

Full API: see **docs/API.md**.

## Testing
```bash
mvn test
```

## Notes
- Uses H2 in-memory DB; replace with Postgres/MySQL by changing `application.properties`.
- Follows simple DTO mapping and layered architecture (Controller → Service → Repository).
