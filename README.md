# Todo Application

The purpose of the application is to give the user a nice journaling and notetaking experience and manage their tasks.

This repository is organized as a simple two-part todo application:

- `backend/` contains the Spring Boot REST API.
- `frontend/` contains the browser UI that calls that API.

## Folder layout

```text
picxy/
  backend/
  frontend/
```

## Run the backend

From `backend/`:

```powershell
.\mvnw.cmd spring-boot:run
```

## Backend features

- Spring Boot REST API
- H2 in-memory database
- Todo entity, repository, service, controller, and DTO packages

## Run the frontend

From `frontend/`:

```powershell
python -m http.server 5500
```

Then open `http://localhost:5500`.

## Notes

- The old PDF/image placeholder content was replaced with a todo app.
- The frontend talks to the backend at `http://localhost:8080/api/todos`.
- Start the backend first if you want the frontend actions to work.
