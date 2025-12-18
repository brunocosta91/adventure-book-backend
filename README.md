# Adventure Book Backend

A Spring Boot REST API for managing interactive adventure books. This backend provides endpoints to browse, search, and retrieve adventure books with their sections and choices.

## Author

**Bruno Costa** - Full Stack Developer
- [GitHub](https://github.com/brunocosta91)
- [LinkedIn](https://www.linkedin.com/in/brunocosta91/)



## Stack and Libraries

### Core Technologies
- **Java 21** - Programming language
- **Spring Boot 3.3.2** - Application framework
- **Maven** - Build and dependency management

### Key Libraries
- **Spring Boot Starter Web** - RESTful web services and embedded Tomcat server
- **Spring Boot Starter Validation** - Bean validation with Hibernate validator
- **Jackson Databind** - JSON serialization/deserialization
- **MapStruct 1.5.5** - Type-safe bean mapping between DTOs and domain models
- **Springdoc OpenAPI 2.3.0** - OpenAPI 3 documentation and Swagger UI

## Prerequisites

- Java 21 or higher
- Maven 3.6+ (or use the Maven wrapper included)

## Steps to Run the Project

1. **Clone the repository** (if not already done)
   ```bash
   git clone https://github.com/brunocosta91/adventure-book-backend.git
   cd adventure-book-backend
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

The application will start on **http://localhost:8080**

## API Documentation

This project includes **Swagger UI** for interactive API documentation and testing.

### Accessing Swagger UI

Once the application is running, you can access the API documentation at:

- **Swagger UI**: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- **OpenAPI JSON**: [http://localhost:8080/openapi](http://localhost:8080/openapi)

The Swagger UI provides:
- Interactive API documentation with all endpoints
- Ability to test API calls directly from the browser
- Request/response schemas and examples
- Parameter descriptions and validation rules

## API Endpoints

### Base URL
```
http://localhost:8080/api/v1
```

### Testing the API

A `request.http` file is included in the project root with ready-to-use HTTP requests for all endpoints. You can use this file with:
- **IntelliJ IDEA** / **WebStorm** - Built-in HTTP Client (click the ▶️ icon next to each request)
- **VS Code** - [REST Client extension](https://marketplace.visualstudio.com/items?itemName=humao.rest-client)

### Endpoints

#### 1. List All Books
- **GET** `/api/v1/books`
- **Description**: Retrieves a list of all available adventure books with summary information
- **Response**: Array of book summaries
- **Example Response**:
  ```json
  [
    {
      "id": "dragon-quest",
      "title": "Dragon Quest",
      "author": "Author Name",
      "difficulty": "MEDIUM"
    }
  ]
  ```

#### 2. Get Book by ID
- **GET** `/api/v1/books/{id}`
- **Description**: Retrieves detailed information about a specific book, including all sections, options, and consequences
- **Path Parameters**:
  - `id` (string) - The unique identifier of the book
- **Response**: Complete book details with sections
- **Example**: `GET /api/v1/books/dragon-quest`
- **Success Response**: `200 OK` with book details
- **Error Response**: `404 NOT FOUND` if book doesn't exist

#### 3. Search/Filter Books
- **POST** `/api/v1/books/search`
- **Description**: Filters books based on difficulty level and/or text search
- **Request Body**:
  ```json
  {
    "text": "dragon",
    "difficulty": "MEDIUM"
  }
  ```
- **Request Parameters**:
  - `text` (string, optional) - Search text to filter books by title or author
  - `difficulty` (string, optional) - Filter by difficulty level (EASY, MEDIUM, HARD)
- **Response**: Array of matching book summaries
- **Example Response**:
  ```json
  [
    {
      "id": "dragon-quest",
      "title": "Dragon Quest",
      "author": "Author Name",
      "difficulty": "MEDIUM"
    }
  ]
  ```

## Configuration

The application configuration can be found in `src/main/resources/application.yml`:

- **Server Port**: 8080 (default)
- **CORS**: Configured to allow cross-origin requests from the frontend

## Project Structure

```
src/main/java/pt/brunocosta/
├── controllers/          # REST API endpoints
├── services/            # Business logic
├── domain/              # Domain models and enums
│   ├── model/          # Entity classes
│   ├── mapper/         # MapStruct mappers
│   └── enums/          # Enumerations (Difficulty, ConsequenceType, etc.)
├── dtos/               # Data Transfer Objects
├── validators/         # Custom validation logic
├── exceptions/         # Custom exceptions
└── configuration/      # Spring configuration classes

src/main/resources/
├── application.yml     # Application configuration
└── books/             # JSON files with adventure book data
```

## Available Books

The application comes pre-loaded with adventure books stored in JSON format:
- The Prisoner
- Dragon Quest
- Pirates of the Jade Sea
- Crystal Caverns

## Development

### Testing
Run tests with:
```bash
mvn test
```

## CORS Configuration

The application is configured to accept requests from frontend applications. CORS settings can be modified in the `CorsConfiguration` class.




