# Batch management — Learning Management System

A web-based **Batch Management Portal** built with Java, Spring Boot, Spring Data MongoDB, HTML, CSS and JavaScript. The application demonstrates how a frontend communicates with REST APIs and how the backend performs CRUD operations on MongoDB documents.

## Features

- **Add Batch** — create a batch with a name and fees.
- **Display Batches** — retrieve and display all available batches.
- **Search Batch** — find a batch using its MongoDB ID.
- **Update Batch** — modify an existing batch's name and fees.
- **Delete Batch** — remove a batch using its ID.
- **Backend Health Check** — check whether the backend is reachable.
- **Dashboard UI** — responsive layout, batch cards, fee summary, client-side filtering and server response display.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming language |
| Spring Boot | Backend application |
| Spring Web MVC | REST API development |
| Spring Data MongoDB | MongoDB integration |
| MongoDB | Persistent document storage |
| HTML & CSS | User interface and styling |
| JavaScript | Frontend logic and API communication |
| JSON | Data exchange format |
| Maven | Build and dependency management |
| Lombok | Boilerplate code reduction |
| Postman | REST API testing |
| Embedded Tomcat | Runs the web application |

## Application Architecture

The application follows a layered architecture. Each layer has a focused responsibility:

| Layer | Responsibility |
|---|---|
| Frontend | Collects user input and displays API results |
| Controller | Handles HTTP requests and responses |
| Service | Contains application logic and delegates operations |
| Repository | Performs database operations through Spring Data MongoDB |
| Entity / Model | Represents batch data |
| MongoDB | Stores batch documents |

### Backend request flow

![Backend Flow](src/main/resources/static/images/backend-flow.png)

A typical request travels from the browser to the controller, then through the service and repository layers to MongoDB. The response returns to the frontend.

### REST API structure

![API Structure](src/main/resources/static/images/api-structure.png)

## REST API Reference

**Base URL:** `http://localhost:8080`

| Operation | HTTP Method | Endpoint | Purpose |
|---|---|---|---|
| Health Check | GET | `/Check` | Check backend availability |
| Add Batch | POST | `/batches` | Create a batch |
| Display Batches | GET | `/batches` | Retrieve all batches |
| Search Batch | GET | `/batches/id/{id}` | Retrieve one batch by ID |
| Update Batch | PUT | `/batches/id/{id}` | Update an existing batch |
| Delete Batch | DELETE | `/batches/id/{id}` | Delete a batch |

### Example request — Add Batch

`POST /batches`

```json
{
  "name": "Java Full Stack",
  "fees": 25000
}
```

### Example request — Update Batch

`PUT /batches/id/{id}`

```json
{
  "name": "Advanced Java",
  "fees": 30000
}
```

### Document fields

| Field | Description |
|---|---|
| `id` | MongoDB-generated document identifier |
| `name` | Batch name |
| `fees` | Batch fees |

The MongoDB ObjectId is generated when a new document is inserted, unless the backend explicitly supplies one.

## Project Structure

The following is the logical responsibility of the main application files. Adjust package paths or filenames in this section if your repository uses different names.

```text
src/
└── main/
    ├── java/
    │   └── .../
    │       ├── controller/
    │       │   └── BatchEntryController.java
    │       ├── service/
    │       │   └── BatchEntryService.java
    │       ├── repository/
    │       │   └── BatchEntryRepository.java
    │       ├── model/
    │       │   └── BatchEntry.java
    │       └── MarvellousFullStackPortalApplication.java
    └── resources/
        ├── static/
        │   └── index.html
        └── application.properties
```

## Getting Started

### Prerequisites

- Java 21
- Maven (or the project's Maven Wrapper)
- MongoDB running locally or a MongoDB connection URI
- IntelliJ IDEA or another Java IDE

### 1. Clone the repository

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
cd <YOUR_PROJECT_DIRECTORY>
```

### 2. Configure MongoDB

Open `src/main/resources/application.properties` and configure the MongoDB connection using the property names already used by your application.

Example configuration (adapt the database name and property key to your project):

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/batch_management
server.port=8080
```

Do not commit database credentials, private connection strings or production secrets.

### 3. Run the application

Using Maven Wrapper on Windows:

```bash
mvnw.cmd spring-boot:run
```

On macOS / Linux:

```bash
./mvnw spring-boot:run
```

Alternatively, run the main Spring Boot application class from your IDE.

### 4. Open the application

Visit:

```text
http://localhost:8080
```

The frontend is served from Spring Boot's `static` resources directory and calls the backend using the `/batches` endpoints.

## Testing the APIs

The REST endpoints can also be tested independently using Postman.

1. Start MongoDB.
2. Start the Spring Boot application.
3. Send requests to the endpoints listed in the API reference.
4. Verify the HTTP status and returned response body.

## Important Notes

- The frontend expects batch responses to expose the batch identifier as a usable string (normally a 24-character MongoDB ObjectId hex string), along with `name` and `fees`.
- The exact JSON serialization of the ID depends on the backend model and Jackson configuration. If the ID is returned as a nested object, update the frontend ID extraction to match the actual API response.
- The documented API uses `GET /batches/id/{id}`, `PUT /batches/id/{id}` and `DELETE /batches/id/{id}` for operations on a specific batch.
- Validate input in the backend as well as the frontend. Frontend validation is not a substitute for server-side validation.

## Learning Outcomes

- Understanding CRUD operations and HTTP methods.
- Building REST APIs with Spring Boot.
- Understanding Controller, Service and Repository layers.
- Connecting Spring Boot with MongoDB using Spring Data MongoDB.
- Sending and receiving JSON data using JavaScript `fetch()`.
- Testing REST APIs using Postman.
- Displaying backend data dynamically in a responsive frontend.

## Future Enhancements

- Student management and batch enrollment.
- Pagination and server-side search.
- Sorting batches by name or fees.
- Input validation and centralized exception handling.
- Authentication and role-based access for administrators.

---

**Built as a Java Full Stack learning project.**
