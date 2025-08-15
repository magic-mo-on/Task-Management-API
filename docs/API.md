# Task API Endpoints

Base URL: `http://localhost:8080/api`

## Model
```json
{
  "id": 1,
  "title": "string",
  "description": "string",
  "status": "TODO|IN_PROGRESS|DONE",
  "priority": "LOW|MEDIUM|HIGH",
  "dueAt": "2025-08-15T10:00:00",
  "createdAt": "2025-08-15T09:00:00",
  "updatedAt": "2025-08-15T09:00:00"
}
```

## Create Task
**POST** `/tasks`
```http
Request:
Content-Type: application/json

{
  "title": "Write tests",
  "description": "Add unit and integration tests",
  "status": "IN_PROGRESS",
  "priority": "HIGH",
  "dueAt": "2025-12-31T12:00:00"
}
```
**Responses**
- `201 Created` + Task
- `400 Bad Request` (validation)

## Get Task
**GET** `/tasks/{id}`
- `200 OK` + Task
- `404 Not Found`

## Update Task
**PUT** `/tasks/{id}` (full update)
- `200 OK` + Task
- `400 Bad Request`
- `404 Not Found`

## Patch Status
**PATCH** `/tasks/{id}/status`
```json
{ "status": "DONE" }
```
- `200 OK` + Task
- `400 Bad Request`
- `404 Not Found`

## Delete Task
**DELETE** `/tasks/{id}`
- `204 No Content`
- `404 Not Found`

## List Tasks (Pagination + Filter)
**GET** `/tasks?status=TODO&page=0&size=10&sort=createdAt,desc`
- `200 OK` + Spring `Page<Task>` format
