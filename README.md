# Bug Tracker System

Simple bug tracker built with Spring Boot + Thymeleaf.

## What This App Does

- Create bugs with title and description.
- View all bugs.
- Filter bugs by status.
- Move status with this flow:
  `OPEN -> IN_PROGRESS -> CLOSED`

## Tech Stack

- Java 17
- Spring Boot (Web + Thymeleaf)
- In-memory storage (no database)

## Project Structure

- `src/main/java/com/example/bugtracker/model` -> data classes (`Bug`, `BugStatus`)
- `src/main/java/com/example/bugtracker/service` -> business logic (`BugService`)
- `src/main/java/com/example/bugtracker/controller` -> API + web controllers
- `src/main/resources/templates` -> Thymeleaf HTML template
- `src/main/resources/static` -> CSS/JS

## Run

```bash
mvn spring-boot:run
```

Open:

- `http://localhost:8080/`

## REST API

- `POST /bugs` -> create bug
- `GET /bugs` -> list all bugs
- `PUT /bugs/{id}` -> update bug status
- `GET /bugs/status/{status}` -> filter by status

Example create request:

```json
{
  "title": "Login issue",
  "description": "User cannot login after reset"
}
```

Example status update:

```json
{
  "status": "IN_PROGRESS"
}
```

## Notes

- Data resets when the app restarts.
- API validation errors return JSON with `error` message.
