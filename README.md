# Todo App — Spring Boot Learning Project

A simple **Todo REST API** built with Java and Spring Boot, designed to teach sophomore students core OOP concepts, layered architecture, and REST API development.

---

## Table of Contents

- [Overview](#overview)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Architecture](#architecture)
- [API Endpoints](#api-endpoints)
- [Prerequisites](#prerequisites)
- [Build](#build)
- [Run](#run)
- [Debug](#debug)
- [Testing the API](#testing-the-api)

---

## Overview

This project demonstrates:
- **Object-Oriented Programming** — encapsulation with a `Todo` model class
- **Layered Architecture** — separating concerns across Controller, Service, and Model layers
- **Dependency Injection** — Spring wires `TodoService` into `TodoController` via constructor injection
- **REST API design** — CRUD operations mapped to HTTP verbs (GET, POST, PUT, DELETE)

---

## Tech Stack

| Technology    | Version |
|---------------|---------|
| Java          | 17      |
| Spring Boot   | 3.4.5   |
| Maven         | 3.6+    |

---

## Project Structure

```
todos/
├── pom.xml                          # Maven build configuration
└── src/
    └── main/
        └── java/
            └── org/pragna/todos/
                ├── TodoApp.java             # Application entry point
                ├── controller/
                │   └── TodoController.java  # HTTP request handlers
                ├── model/
                │   └── Todo.java            # Todo data model
                └── service/
                    └── TodoService.java     # Business logic layer
```

---

## Architecture

```
HTTP Request
     │
     ▼
┌─────────────────┐
│ TodoController  │  ← @RestController  (handles HTTP, delegates to service)
└────────┬────────┘
         │ calls
         ▼
┌─────────────────┐
│  TodoService    │  ← @Service         (business logic, manages in-memory list)
└────────┬────────┘
         │ uses
         ▼
┌─────────────────┐
│     Todo        │  ← Plain Java class (id, title, completed)
└─────────────────┘
```

### Key Classes

| Class | Annotation | Responsibility |
|---|---|---|
| `TodoApp` | `@SpringBootApplication` | Bootstraps the Spring context |
| `TodoController` | `@RestController` | Maps HTTP endpoints to service calls |
| `TodoService` | `@Service` | Holds in-memory todo list and CRUD logic |
| `Todo` | — | Data model with `id`, `title`, `completed` fields |

> **Note:** Data is stored in memory (a `List<Todo>`) and resets every time the application restarts. There is no database in this project.

---

## API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| GET    | `/`        | Get all todos |
| POST   | `/add`     | Add a new todo |
| PUT    | `/update`  | Update an existing todo |
| DELETE | `/delete`  | Delete a todo |

The server runs on **`http://localhost:8080`** by default.

---

## Prerequisites

1. **Java 17** — verify with:
   ```bash
   java -version
   ```
2. **Maven 3.6+** — verify with:
   ```bash
   mvn -version
   ```
   > On macOS, install via Homebrew: `brew install openjdk@17 maven`

---

## Build

### Compile only

```bash
mvn compile
```

### Compile and package into a JAR

```bash
mvn package
```

The JAR is produced at `target/todos-1.0-SNAPSHOT.jar`.

### Skip tests during build (no tests yet)

```bash
mvn package -DskipTests
```

### Clean and rebuild from scratch

```bash
mvn clean package -DskipTests
```

---

## Run

### Option 1 — Maven Spring Boot plugin (recommended during development)

```bash
mvn spring-boot:run
```

### Option 2 — Run the packaged JAR directly

```bash
java -jar target/todos-1.0-SNAPSHOT.jar
```

You should see output ending with:

```
Started TodoApp in X.XXX seconds (process running for X.XXX)
```

The API is now available at `http://localhost:8080`.

### Change the port

Add to `src/main/resources/application.properties`:

```properties
server.port=9090
```

---

## Debug

### VS Code

1. Open the project folder in VS Code.
2. Install the **Extension Pack for Java** (identifier: `vscjava.vscode-java-pack`) if not already installed.
3. Open `TodoApp.java`.
4. Set breakpoints by clicking in the gutter (left of line numbers).
5. Open the **Run and Debug** panel (`Ctrl+Shift+D` / `Cmd+Shift+D`).
6. Click **"Run and Debug"** and choose **"Java"** when prompted — VS Code auto-detects the main class.
7. Use the debug toolbar to **Step Over** (`F10`), **Step Into** (`F11`), or **Continue** (`F5`).

Alternatively, add a `launch.json` under `.vscode/`:

```json
{
  "version": "0.2.0",
  "configurations": [
    {
      "type": "java",
      "name": "TodoApp",
      "request": "launch",
      "mainClass": "org.pragna.todos.TodoApp",
      "projectName": "todos"
    }
  ]
}
```

### IntelliJ IDEA

1. Open the project (`File → Open` → select the `todos` folder).
2. Wait for Maven import to finish.
3. Open `TodoApp.java`.
4. Click the green **Run** arrow next to the `main` method to run, or right-click → **Debug 'TodoApp'**.
5. Set breakpoints by clicking in the gutter.

### Remote Debug (attach to a running JVM)

Start the app with debug agent enabled:

```bash
java -agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:5005 \
     -jar target/todos-1.0-SNAPSHOT.jar
```

Then attach from VS Code or IntelliJ on port **5005**.

VS Code `launch.json` for attach mode:

```json
{
  "type": "java",
  "name": "Attach to TodoApp",
  "request": "attach",
  "hostName": "localhost",
  "port": 5005
}
```

---

## Testing the API

Use `curl` from the terminal or a tool like [Postman](https://www.postman.com/) / [Bruno](https://www.usebruno.com/).

### Get all todos

```bash
curl http://localhost:8080/
```

Expected response:

```json
[
  {"id": 1, "title": "Buy groceries", "completed": false},
  {"id": 2, "title": "Walk the dog",  "completed": true}
]
```

### Add a todo

```bash
curl -X POST http://localhost:8080/add \
     -H "Content-Type: application/json" \
     -d '{"id": 3, "title": "Read a book", "completed": false}'
```

### Update a todo

```bash
curl -X PUT http://localhost:8080/update \
     -H "Content-Type: application/json" \
     -d '{"id": 1, "title": "Buy groceries", "completed": true}'
```

### Delete a todo

```bash
curl -X DELETE "http://localhost:8080/delete?id=1"
```

---

## Learning Exercises

1. Wire the `id` parameter into the `DELETE /delete` endpoint in `TodoController`.
2. Wire the request body into `POST /add` using `@RequestBody`.
3. Wire the request body and path variable into `PUT /update` using `@RequestBody` and `@RequestParam`.
4. Add input validation — what happens if a todo with the same `id` is added twice?
5. Replace the in-memory list with a database using Spring Data JPA and H2.
