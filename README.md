# Spring Boot Library Workshop

A complete beginner demo for a 3-hour backend workshop. The API stores a small
library catalogue in a local MySQL server and demonstrates the layers in:

```text
HTTP request
    -> Controller -> Service -> Repository -> JPA Entity -> MySQL
    <- DTO       <- business <- Spring Data  <- entity   <- table
```

## Prerequisites

- Java 21
- Maven 3.9+
- MySQL 8 running locally
- IntelliJ IDEA, VS Code, or another Java editor

## MySQL setup

Connect as a MySQL administrator and run:

```bash
mysql -u root -p < src/main/resources/db-setup.sql
```

The setup script creates the `workshop` database and grants the `library_user`
account access to it. The application uses these defaults:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/workshop?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
server.port=8082
server.servlet.context-path=/library
```

Start the application with the workshop user:

```bash
DB_USERNAME=library_user DB_PASSWORD=library_password mvn spring-boot:run
```

On Windows PowerShell:

```powershell
$env:DB_USERNAME="library_user"
$env:DB_PASSWORD="library_password"
mvn spring-boot:run
```

The application creates or updates the `books` table with
`spring.jpa.hibernate.ddl-auto=update`. The `demo` profile inserts five sample
books once when the table is empty. For an empty database, start with
`SPRING_PROFILES_ACTIVE=none`.

## Use the API

- Swagger UI: <http://localhost:8082/library/docs>
- OpenAPI JSON: <http://localhost:8082/library/v3/api-docs>
- H2 health check is not required; the configured API runs against MySQL.
- Ready-to-run requests: `requests.http` (IntelliJ's HTTP client or VS Code REST Client)
- The configured server context path is `/library`, so every API endpoint starts
  with `http://localhost:8082/library`.

Example:

```bash
curl "http://localhost:8082/library/api/books?page=0&size=5&sortBy=title&direction=asc"
```

## Layer guide

| Layer | Main file | Responsibility |
|---|---|---|
| Entity | `Book.java` | Maps Java state to the `books` table |
| DTO | `CreateBookRequest.java`, `BookResponse.java` | Defines safe API input and output contracts |
| Repository | `BookRepository.java` | Database operations and query derivation |
| Service | `BookService.java` | Business rules and transactions |
| Controller | `BookController.java` | HTTP routes, status codes and request validation |
| API docs | `OpenApiConfig.java` | Swagger/OpenAPI title and description |

## Important Maven concepts

`pom.xml` is the project recipe. Dependencies are downloaded as Maven libraries
from the group/artifact/version coordinates. The Spring Boot parent supplies
compatible dependency versions, and the Maven plugin packages/runs the app.
Spring Boot is an opinionated layer on the Spring Framework: it configures the
selected framework modules (Spring MVC, Spring Data JPA, validation, etc.) and
provides an embedded server.

## Production note

`ddl-auto=update` and sample data are deliberately simple for teaching. In a
real deployment, version and review schema changes with Flyway or Liquibase,
use `ddl-auto=validate`, and provide secrets through a secret manager rather
than defaults in a properties file.

## Verify

```bash
mvn test
mvn package
```
