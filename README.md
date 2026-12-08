
# Greeting App Development

## Overview

The Greeting App is a RESTful web application developed using Java and Spring Boot. It allows users to generate personalized greeting messages and perform CRUD operations such as creating, retrieving, updating and deleting greeting messages from a database.

The application follows a layered architecture consisting of Controller, Service, Model and Repository layers.

## Technologies Used

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- REST API
- JSON
- cURL

## Project Structure

```text
greetingapp/
├── src/main/java/com/example/greetingapp/
│   ├── GreetingAppApplication.java
│   ├── controller/
│   │   └── GreetingController.java
│   ├── service/
│   │   └── GreetingService.java
│   ├── model/
│   │   └── Greeting.java
│   └── repository/
│       └── GreetingRepository.java
├── src/main/resources/
│   └── application.properties
├── pom.xml
└── README.md
```

## Application Architecture

```text
Client (cURL / Browser / Postman)
               |
               v
      GreetingController
               |
               v
       GreetingService
               |
               v
      GreetingRepository
               |
               v
          H2 Database
```

- Controller Layer: Handles HTTP requests and returns JSON responses.
- Service Layer: Contains the business logic of the application.
- Model Layer: Represents the greeting entity.
- Repository Layer: Performs database operations using Spring Data JPA.
- Database: Stores greeting messages.

## Use Cases

### UC1: Return JSON for Different HTTP Methods

Implemented GreetingController to handle GET, POST, PUT and DELETE requests and return corresponding JSON responses.

Testing using cURL:

```bash
curl -X GET http://localhost:8080/greeting/test

curl -X POST http://localhost:8080/greeting/test

curl -X PUT http://localhost:8080/greeting/test

curl -X DELETE http://localhost:8080/greeting/test
```

Sample output:

```json
{
    "message": "Hello from GET"
}
```

### UC2: Greeting Using Service Layer

Extended GreetingController to communicate with GreetingService using dependency injection.

The service layer returns a simple greeting message, "Hello World".

```bash
curl http://localhost:8080/greeting/hello
```

Output:

```json
{
    "message": "Hello World"
}
```

### UC3: Personalized Greeting Message

Implemented personalized greeting messages based on the first name and last name provided by the user.

The application supports:

- Both first name and last name.
- Only first name.
- Only last name.
- No name, returning Hello World.

```bash
curl "http://localhost:8080/greeting?firstName=John&lastName=Doe"

curl "http://localhost:8080/greeting?firstName=John"

curl "http://localhost:8080/greeting?lastName=Doe"

curl http://localhost:8080/greeting
```

Expected outputs:

| Input | Greeting Message |
|---|---|
| First Name and Last Name | Hello John Doe |
| First Name Only | Hello John |
| Last Name Only | Hello Doe |
| No Input | Hello World |

### UC4: Save Greeting Message in Repository

Implemented GreetingRepository using JpaRepository to store greeting messages in the H2 database.

Each greeting is assigned a unique ID automatically.

```bash
curl -X POST "http://localhost:8080/greeting?firstName=John&lastName=Doe"
```

Sample output:

```json
{
    "id": 1,
    "message": "Hello John Doe"
}
```

Repository method used: `save()`

### UC5: Find Greeting Message by ID

Implemented functionality to retrieve a specific greeting message using its unique ID.

If the greeting does not exist, the application returns HTTP 404 Not Found.

```bash
curl http://localhost:8080/greeting/1
```

Sample output:

```json
{
    "id": 1,
    "message": "Hello John Doe"
}
```

Repository method used: `findById()`

### UC6: List All Greeting Messages

Implemented functionality to retrieve all greeting messages stored in the database.

```bash
curl http://localhost:8080/greeting/all
```

Sample output:

```json
[
    {
        "id": 1,
        "message": "Hello John Doe"
    },
    {
        "id": 2,
        "message": "Hello Alice"
    }
]
```

Repository method used: `findAll()`

### UC7: Edit Greeting Message

Implemented functionality to update an existing greeting message using its unique ID.

The updated message is received through the JSON request body.

```bash
curl -X PUT http://localhost:8080/greeting/1 \
-H "Content-Type: application/json" \
-d '{"message":"Good Morning John"}'
```

Sample output:

```json
{
    "id": 1,
    "message": "Good Morning John"
}
```

Repository methods used: `findById()` and `save()`

### UC8: Delete Greeting Message

Implemented functionality to delete an existing greeting message from the database using its unique ID.

```bash
curl -X DELETE http://localhost:8080/greeting/1
```

Output:

```json
{
    "message": "Greeting deleted successfully"
}
```

Repository methods used: `findById()` and `delete()`

## API Endpoints

| Use Case | HTTP Method | Endpoint | Description |
|---|---|---|---|
| UC1 | GET | /greeting/test | Test GET request |
| UC1 | POST | /greeting/test | Test POST request |
| UC1 | PUT | /greeting/test | Test PUT request |
| UC1 | DELETE | /greeting/test | Test DELETE request |
| UC2 | GET | /greeting/hello | Return Hello World |
| UC3 | GET | /greeting | Generate personalized greeting |
| UC4 | POST | /greeting | Save greeting message |
| UC5 | GET | /greeting/{id} | Find greeting by ID |
| UC6 | GET | /greeting/all | Retrieve all greetings |
| UC7 | PUT | /greeting/{id} | Update greeting message |
| UC8 | DELETE | /greeting/{id} | Delete greeting message |

## Database Configuration

The application uses a file-based H2 database to store greeting messages.

Configuration in `application.properties`:

```properties
spring.application.name=greetingapp

server.port=8080

spring.datasource.url=jdbc:h2:file:./data/greetingdb
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

## Database Table

Table Name: GREETING

| Column | Data Type | Description |
|---|---|---|
| id | Long | Auto-generated primary key |
| message | String | Greeting message |

## How to Run the Application

### Prerequisites

- Java 17 or above
- Maven or Maven Wrapper
- IntelliJ IDEA, Eclipse or VS Code

### Build the Application

```bash
mvn clean install
```

### Run the Application

```bash
mvn spring-boot:run
```

Alternatively, using Maven Wrapper:

```bash
./mvnw spring-boot:run
```

The application runs at:

http://localhost:8080

## Accessing the H2 Database

Open the following URL in a browser:

http://localhost:8080/h2-console

Enter the following credentials:

| Property | Value |
|---|---|
| Driver Class | org.h2.Driver |
| JDBC URL | jdbc:h2:file:./data/greetingdb |
| Username | sa |
| Password | Empty |

Execute the following SQL query to view all stored greetings:

```sql
SELECT * FROM GREETING;
```

## CRUD Operations

| Operation | HTTP Method | JPA Method |
|---|---|---|
| Create | POST | save() |
| Read | GET | findById(), findAll() |
| Update | PUT | save() |
| Delete | DELETE | delete() |

## Important Spring Boot Annotations

| Annotation | Purpose |
|---|---|
| @SpringBootApplication | Starts the Spring Boot application |
| @RestController | Handles REST API requests |
| @RequestMapping | Defines the base URL |
| @GetMapping | Handles GET requests |
| @PostMapping | Handles POST requests |
| @PutMapping | Handles PUT requests |
| @DeleteMapping | Handles DELETE requests |
| @RequestParam | Retrieves query parameters |
| @PathVariable | Retrieves values from the URL |
| @RequestBody | Converts JSON into a Java object |
| @Service | Defines the service layer |
| @Repository | Defines the repository layer |
| @Entity | Maps a Java class to a database table |
| @Id | Defines the primary key |
| @GeneratedValue | Automatically generates primary key values |

## Concepts Covered

- Spring Boot application development
- RESTful web services
- HTTP request methods
- JSON request and response handling
- Layered architecture
- Dependency injection
- Constructor injection
- Method overloading
- Spring Data JPA
- Hibernate ORM
- H2 Database integration
- CRUD operations
- Exception handling
- Optional class
- Java Collections
- API testing using cURL

## Conclusion

The Greeting App demonstrates the development of a RESTful web application using Spring Boot. All eight use cases cover the basic concepts of REST APIs, service layer implementation, personalized greeting generation and database CRUD operations.

The application provides a modular structure that separates request handling, business logic and database operations, making the code easier to understand, maintain and extend.
