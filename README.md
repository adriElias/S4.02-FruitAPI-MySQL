# 🍎 fruit-api-MySQL

A production-ready RESTful API built with **Spring Boot** and **MySQL** for managing fruits and their providers.  
Developed as part of the **IT Academy Sprint 4** backend curriculum.

---

## 📑 Table of Contents

1. [Project Overview](#1-project-overview)
2. [Features](#2-features)
3. [Project Structure](#3-project-structure)
4. [Architecture](#4-architecture)
5. [Requirements](#5-requirements)
6. [Installation & Setup](#6-installation--setup)
7. [Running the Application](#7-running-the-application)
8. [API Endpoints](#8-api-endpoints)
9. [Database Schema](#9-database-schema)
10. [Testing](#10-testing)
11. [Docker Support](#11-docker-support)
12. [Troubleshooting](#12-troubleshooting)
13. [Diagrams & Technical Decisions](#13-diagrams--technical-decisions)
14. [License](#14-license)

---

## 1. Project Overview

**fruit-api-MySQL** is a RESTful API that exposes CRUD operations for two entities:

- **Provider** — a company or supplier that provides fruits.
- **Fruit** — a product associated with a specific provider.

The API enforces a **Many-to-One** relationship between fruits and providers: each fruit belongs to exactly one provider, while a provider can supply many fruits.

### Technologies Used

| Technology | Version | Purpose |
|---|---|---|
| Java | 21 | Programming language |
| Spring Boot | 4.0.x | Application framework |
| Spring Web MVC | — | REST controllers |
| Spring Data JPA | — | ORM / data access layer |
| Hibernate | — | JPA implementation |
| Spring Validation | — | DTO field validation |
| MySQL | 8.0 | Production database |
| H2 | — | In-memory database for tests |
| Lombok | — | Boilerplate reduction |
| Docker | — | Containerisation |
| Docker Compose | — | Multi-container orchestration |
| Maven | 3.x | Build tool |

---

## 2. Features

- ✅ Full **CRUD for Providers** (`/providers`)
- ✅ Full **CRUD for Fruits** (`/fruits`)
- ✅ **Many-to-One** relationship: `Fruit → Provider` via foreign key `provider_id`
- ✅ **Filter fruits** by `providerId` query parameter
- ✅ **DTO-based validation** with `@NotBlank`, `@NotNull`, `@Positive`
- ✅ **Global exception handling** (`@RestControllerAdvice`) with meaningful HTTP status codes
- ✅ Prevents deleting a provider that still has fruits assigned (`400 Bad Request`)
- ✅ **MySQL persistence** with Hibernate auto DDL
- ✅ **Integration tests** with MockMvc + H2 in-memory database
- ✅ **Multi-stage Dockerfile** (JDK builder → JRE runtime, Alpine-based)
- ✅ **Docker Compose** with health checks, named volumes, and a shared network
- ✅ **Adminer** web UI for database inspection
- ✅ Credentials managed via **`.env` file** (never hardcoded)

---

## 3. Project Structure

```
fruit-api-MySQL/
├── .env                          ← Local credentials (git-ignored)
├── .env.example                  ← Template for new contributors
├── .gitignore
├── Dockerfile                    ← Multi-stage build
├── docker-compose.yml            ← MySQL + App + Adminer
├── mvnw / mvnw.cmd
├── pom.xml
└── src/
    ├── main/
    │   ├── java/cat/itacademy/s04/t02/n02/fruit_api_MySQL/
    │   │   ├── FruitApiMySqlApplication.java
    │   │   ├── exception/
    │   │   │   ├── FruitNotFoundException.java
    │   │   │   ├── GlobalExceptionHandler.java
    │   │   │   ├── ProviderAlreadyExistsException.java
    │   │   │   ├── ProviderHasFruitsException.java
    │   │   │   └── ProviderNotFoundException.java
    │   │   ├── fruit/
    │   │   │   ├── controllers/
    │   │   │   │   └── FruitController.java
    │   │   │   ├── model/
    │   │   │   │   ├── Fruit.java
    │   │   │   │   └── dto/
    │   │   │   │       └── FruitDTO.java
    │   │   │   ├── repository/
    │   │   │   │   └── FruitRepository.java
    │   │   │   └── services/
    │   │   │       └── FruitService.java
    │   │   └── provider/
    │   │       ├── controllers/
    │   │       │   └── ProviderController.java
    │   │       ├── model/
    │   │       │   ├── Provider.java
    │   │       │   └── dto/
    │   │       │       └── ProviderDTO.java
    │   │       ├── repository/
    │   │       │   └── ProviderRepository.java
    │   │       └── services/
    │   │           └── ProviderService.java
    │   └── resources/
    │       └── application.properties
    └── test/
        ├── java/cat/itacademy/s04/t02/n02/fruit_api_MySQL/
        │   ├── FruitApiMySqlApplicationTests.java
        │   └── controllers/
        │       ├── FruitControllerTest.java
        │       └── ProviderControllerTest.java
        └── resources/
            └── application.properties   ← H2 in-memory config
```

---

## 4. Architecture

The project follows a classic **Layered Architecture** (N-Tier):

```
HTTP Request
     │
     ▼
┌──────────────────────┐
│   Controller Layer   │  @RestController  – receives HTTP, delegates to service
└─────────┬────────────┘
          │
          ▼
┌──────────────────────┐
│    Service Layer     │  @Service         – business logic, entity ↔ DTO mapping
└─────────┬────────────┘
          │
          ▼
┌──────────────────────┐
│  Repository Layer    │  JpaRepository    – database access via Spring Data JPA
└─────────┬────────────┘
          │
          ▼
┌──────────────────────┐
│  Database (MySQL)    │  Hibernate ORM    – maps entities to tables
└──────────────────────┘
```

### Layer Responsibilities

| Layer | Classes | Responsibility |
|---|---|---|
| **Controller** | `FruitController`, `ProviderController` | Map HTTP verbs/paths → service calls; return `ResponseEntity` |
| **Service** | `FruitService`, `ProviderService` | Business rules, validation, entity ↔ DTO mapping, exception throwing |
| **Repository** | `FruitRepository`, `ProviderRepository` | Extend `JpaRepository`; query the database |
| **Entity** | `Fruit`, `Provider` | JPA-annotated POJOs mapped to database tables |
| **DTO** | `FruitDTO`, `ProviderDTO` | Data transfer objects with validation annotations |
| **Exception** | `GlobalExceptionHandler` + custom exceptions | Centralised error handling with `@RestControllerAdvice` |

---

## 5. Requirements

| Tool | Minimum Version |
|---|---|
| JDK | 21 |
| Maven | 3.8+ (or use `./mvnw`) |
| MySQL | 8.0 |
| Docker *(optional)* | 24+ |
| Docker Compose *(optional)* | v2+ |

### Configure `application.properties`

The application reads database credentials from **environment variables** with sensible defaults:

```properties
# src/main/resources/application.properties
spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/fruit_api_mysql?createDatabaseIfNotExist=true&serverTimezone=UTC}
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD:}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=${JPA_DDL_AUTO:update}
spring.jpa.show-sql=true
```

Export the variables before running locally:

```bash
export DB_URL=jdbc:mysql://localhost:3306/fruit_api_mysql?createDatabaseIfNotExist=true&serverTimezone=UTC
export DB_USERNAME=root
export DB_PASSWORD=secret
```

---

## 6. Installation & Setup

### Clone the repository

```bash
git clone https://github.com/your-username/fruit-api-MySQL.git
cd fruit-api-MySQL
```

### Option A — Local MySQL

1. Start your local MySQL instance (XAMPP, Homebrew, etc.).
2. The database is created automatically via `createDatabaseIfNotExist=true`, or manually:

```sql
CREATE DATABASE IF NOT EXISTS fruit_api_mysql;
```

3. Set environment variables:

```bash
export DB_USERNAME=root
export DB_PASSWORD=your_password
```

### Option B — Docker Compose *(recommended)*

```bash
cp .env.example .env   # fill in your credentials
docker compose up -d --build
```

---

## 7. Running the Application

### 7.1 Local (Maven)

```bash
# Run directly
./mvnw spring-boot:run

# Or build the JAR first, then run
./mvnw package -DskipTests
java -jar target/fruit-api-MySQL-*.jar
```

API available at → `http://localhost:8080`

### 7.2 Standalone Docker

```bash
# Build the image
docker build -t fruit-api-mysql:latest .

# Run with DB variables
docker run -p 8080:8080 \
  -e DB_URL="jdbc:mysql://host.docker.internal:3306/fruit_api_mysql?createDatabaseIfNotExist=true&serverTimezone=UTC" \
  -e DB_USERNAME=root \
  -e DB_PASSWORD=secret \
  fruit-api-mysql:latest
```

### 7.3 Docker Compose

```bash
docker compose up -d --build   # start all services
docker compose logs -f         # follow live logs
docker compose down            # stop (data persists)
docker compose down -v         # stop + delete all data
```

| Service | URL |
|---|---|
| **fruit-api** | http://localhost:8080 |
| **Adminer** (DB UI) | http://localhost:8081 |

---

## 8. API Endpoints

**Base URL:** `http://localhost:8080`  
All bodies use `Content-Type: application/json`.

---

### 🏭 Providers — `/providers`

#### `POST /providers` — Create a provider

```json
// Request body
{
  "name": "FruitsCorp",
  "country": "Spain"
}

// Response 201 Created
{
  "id": 1,
  "name": "FruitsCorp",
  "country": "Spain"
}
```

---

#### `GET /providers` — Get all providers

```json
// Response 200 OK
[
  { "id": 1, "name": "FruitsCorp", "country": "Spain" },
  { "id": 2, "name": "FreshFruits", "country": "Italy" }
]
```

---

#### `GET /providers/{id}` — Get provider by ID

```
200 OK  →  { "id": 1, "name": "FruitsCorp", "country": "Spain" }
404     →  "Provider not found with id: 1"
```

---

#### `PUT /providers/{id}` — Update a provider

```json
// Request body
{ "name": "FruitsCorp Updated", "country": "Portugal" }

// Response 200 OK
{ "id": 1, "name": "FruitsCorp Updated", "country": "Portugal" }
```

---

#### `DELETE /providers/{id}` — Delete a provider

```
200 OK  →  provider deleted
400     →  "Cannot delete provider: it still has fruits associated."
404     →  provider not found
```

---

### 🍊 Fruits — `/fruits`

#### `POST /fruits` — Create a fruit

```json
// Request body
{
  "name": "Apple",
  "weightInKilos": 5,
  "providerId": 1
}

// Response 201 Created
{
  "id": 1,
  "name": "Apple",
  "weightInKilos": 5,
  "providerId": 1
}
```

---

#### `GET /fruits?providerId={id}` — Get fruits by provider

```
GET /fruits?providerId=1

200 OK  →  [ { "id": 1, "name": "Apple", "weightInKilos": 5, "providerId": 1 } ]
404     →  provider not found
```

---

#### `GET /fruits/{id}` — Get fruit by ID

```
200 OK  →  { "id": 1, "name": "Apple", "weightInKilos": 5, "providerId": 1 }
404     →  fruit not found
```

---

#### `PUT /fruits/{id}` — Update a fruit

```json
// Request body
{ "name": "Green Apple", "weightInKilos": 3, "providerId": 2 }

// Response 200 OK
{ "id": 1, "name": "Green Apple", "weightInKilos": 3, "providerId": 2 }
```

---

#### `DELETE /fruits/{id}` — Delete a fruit

```
200 OK  →  fruit deleted
404     →  fruit not found
```

---

#### Validation Error — `400 Bad Request`

When a DTO field fails validation the response is a map of field → message:

```json
{
  "name": "Name must not be blank",
  "weightInKilos": "Weight must be positive",
  "providerId": "ProviderId is required"
}
```

---

#### Endpoint Summary

| Method | Path | Description | Success | Error |
|---|---|---|---|---|
| `POST` | `/providers` | Create provider | `201` | `400` |
| `GET` | `/providers` | Get all providers | `200` | — |
| `GET` | `/providers/{id}` | Get provider by ID | `200` | `404` |
| `PUT` | `/providers/{id}` | Update provider | `200` | `400`, `404` |
| `DELETE` | `/providers/{id}` | Delete provider | `200` | `400`, `404` |
| `POST` | `/fruits` | Create fruit | `201` | `400`, `404` |
| `GET` | `/fruits?providerId={id}` | Get fruits by provider | `200` | `404` |
| `GET` | `/fruits/{id}` | Get fruit by ID | `200` | `404` |
| `PUT` | `/fruits/{id}` | Update fruit | `200` | `400`, `404` |
| `DELETE` | `/fruits/{id}` | Delete fruit | `200` | `404` |

---

## 9. Database Schema

### Entity Relationship

```
┌──────────────────────┐          ┌───────────────────────────┐
│       provider       │          │           fruit            │
├──────────────────────┤          ├───────────────────────────┤
│ id       BIGINT (PK) │◄────┐    │ id           BIGINT (PK)  │
│ name     VARCHAR     │     └────│ provider_id  BIGINT (FK)  │
│ country  VARCHAR     │          │ name         VARCHAR       │
└──────────────────────┘          │ weight_in_kilos  INT       │
                                  └───────────────────────────┘
         1 (Provider)  ──────────────── N (Fruit)
```

### Equivalent SQL

```sql
CREATE TABLE provider (
    id      BIGINT AUTO_INCREMENT PRIMARY KEY,
    name    VARCHAR(255) NOT NULL,
    country VARCHAR(255) NOT NULL
);

CREATE TABLE fruit (
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,
    name             VARCHAR(255) NOT NULL,
    weight_in_kilos  INT NOT NULL,
    provider_id      BIGINT,
    CONSTRAINT fk_fruit_provider
        FOREIGN KEY (provider_id) REFERENCES provider(id)
);
```

> Hibernate generates these tables automatically via `spring.jpa.hibernate.ddl-auto=update`.

---

## 10. Testing

Tests use **Spring Boot integration testing** with **MockMvc** and an **H2 in-memory database** — no external MySQL instance is required.

### Test configuration (`src/test/resources/application.properties`)

```properties
spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=create-drop
```

### Test classes

| Class | Coverage |
|---|---|
| `FruitControllerTest` | `createFruit`, `getFruitsByProviderId`, `deleteFruit`, `updateFruit` — happy paths + all error scenarios |
| `ProviderControllerTest` | Full CRUD: create, list, get by ID, update, delete (including constraint violations) |

### Annotations used

```java
@SpringBootTest           // loads the full application context
@AutoConfigureMockMvc     // auto-configures MockMvc
@AutoConfigureTestDatabase(replace = NONE) // uses H2 from test properties
```

A `@BeforeEach` block **clears all repositories** before each test to guarantee isolation:

```java
@BeforeEach
void setUp() {
    fruitRepository.deleteAll();
    providerRepository.deleteAll();
}
```

### Run the tests

```bash
# All tests
./mvnw test

# Single class
./mvnw test -Dtest=FruitControllerTest

# Full build + test report
./mvnw verify
# HTML report → target/surefire-reports/
```

---

## 11. Docker Support

### Dockerfile (Multi-stage build)

```
Stage 1 – Builder  (eclipse-temurin:21-jdk-alpine)
  ├── COPY mvnw + pom.xml
  ├── RUN ./mvnw dependency:go-offline   ← cached layer (only re-runs if pom.xml changes)
  ├── COPY src/
  └── RUN ./mvnw package -DskipTests    → fruit-api-MySQL.jar

Stage 2 – Runtime  (eclipse-temurin:21-jre-alpine)
  ├── addgroup / adduser  (non-root user)
  ├── WORKDIR /app
  ├── COPY --from=builder fruit-api-MySQL.jar
  ├── USER appuser
  ├── ENV DB_URL / DB_USERNAME / DB_PASSWORD
  ├── EXPOSE 8080
  └── ENTRYPOINT ["java", "-jar", "/app/fruit-api-MySQL.jar"]
```

The final image contains **only the JRE and the JAR** (~120 MB).

### docker-compose.yml Services

| Service | Image | Port | Purpose |
|---|---|---|---|
| `mysql` | `mysql:8.0` | `3306` | Production database with healthcheck |
| `fruit-api` | Built from `Dockerfile` | `8080` | Spring Boot application |
| `adminer` | `adminer:latest` | `8081` | Lightweight web database manager |

### Environment Variables (`.env`)

```dotenv
# MySQL service
MYSQL_ROOT_PASSWORD=root
MYSQL_DATABASE=fruitdb
MYSQL_USER=fruituser
MYSQL_PASSWORD=fruitpass

# Spring Boot DB connection (fruit-api service)
DB_URL=jdbc:mysql://mysql:3306/fruitdb?createDatabaseIfNotExist=true&serverTimezone=UTC
DB_USERNAME=fruituser
DB_PASSWORD=fruitpass
```

> Copy `.env.example` → `.env` and set your own values.  
> `.env` is listed in `.gitignore` and **must never be committed**.

### Docker commands

```bash
# Build and start all services
docker compose up -d --build

# Rebuild only the app (MySQL keeps running)
docker compose up -d --build fruit-api

# Live logs
docker compose logs -f fruit-api

# Container status
docker compose ps

# MySQL CLI inside the container
docker exec -it fruit-api-mysql mysql -u fruituser -pfruitpass fruitdb

# Adminer web UI
open http://localhost:8081
# Server: mysql | User: fruituser | Password: fruitpass | DB: fruitdb

# Stop (data persists in volume)
docker compose down

# Stop + delete all data
docker compose down -v
```

---

## 12. Troubleshooting

### ❌ `Failed to configure a DataSource`

**Cause:** Missing or incorrect database URL.  
**Fix:** Ensure environment variables are exported or the `.env` file exists with valid values:

```bash
export DB_URL=jdbc:mysql://localhost:3306/fruit_api_mysql?createDatabaseIfNotExist=true&serverTimezone=UTC
export DB_USERNAME=root
export DB_PASSWORD=your_password
```

---

### ❌ `Communications link failure` / `Connection refused`

**Cause:** MySQL is not running, or the hostname is wrong.  
**Fix:**
- **Local:** start MySQL (`sudo service mysql start` or via XAMPP).
- **Docker Compose:** the Spring Boot app must use `mysql` (the service name) as host — **never `localhost`**.

---

### ❌ Port `8080` already in use

```bash
# Find the blocking process
lsof -i :8080

# Stop the conflicting Docker container
docker stop <container_name>

# Or remap the port in docker-compose.yml
ports:
  - "8082:8080"
```

---

### ❌ `Access denied for user 'fruituser'`

MySQL was initialised with different credentials than those in `.env`.  
**Fix:** destroy the volume and recreate:

```bash
docker compose down -v
docker compose up -d
```

---

### ❌ Tables don't exist after startup

Verify `spring.jpa.hibernate.ddl-auto=update` is active and check the logs:

```bash
docker compose logs fruit-api | grep -i hibernate
```

---

## 13. Diagrams & Technical Decisions

### Request Lifecycle

```
Client (JSON over HTTP)
  │
  ▼
Controller  ── @Valid ──►  DTO validation (NotBlank, Positive, NotNull)
  │                              │
  │                         400 Bad Request (on failure)
  ▼
Service  ──── business rules ────────────────────────────────┐
  │   • Verify provider exists before creating a fruit        │
  │   • Verify no fruits exist before deleting a provider     │
  │   • Map Entity ↔ DTO                                      │
  ▼                                                           │
Repository  (JpaRepository → Hibernate → MySQL)              │
  │                                                           │
  ▼ (on domain error)                                         │
GlobalExceptionHandler  ◄───────────────────────────────────-┘
  │   FruitNotFoundException      → 404
  │   ProviderNotFoundException   → 404
  │   ProviderHasFruitsException  → 400
  │   ProviderAlreadyExists       → 400
  │   MethodArgumentNotValid      → 400 (field map)
  │   General Exception           → 500
  ▼
Client receives structured JSON error response
```

### Technical Decision Justification

| Decision | Justification |
|---|---|
| **Manual DTO mapping** (no MapStruct) | Keeps dependencies minimal; project scope does not justify code-generation overhead |
| **`@RestControllerAdvice`** centralised handler | Single responsibility: all error-to-HTTP mapping in one place; controllers stay clean |
| **`ddl-auto=update`** in development | Convenient for local development; production environments should use Flyway or Liquibase migrations |
| **Multi-stage Docker build** | Final image ~120 MB (JRE-only) vs ~400 MB with JDK; reduces attack surface and image size |
| **Non-root Docker user** | JVM process cannot write outside `/app` even if compromised; security best practice |
| **H2 for tests** | No external database needed in CI; `create-drop` guarantees a clean isolated state per test run |
| **`depends_on` + MySQL `healthcheck`** | Prevents Spring Boot from starting before MySQL actually accepts connections, avoiding startup race conditions |
| **`.env` + `.env.example`** | Credentials never appear in VCS; `.env.example` documents required variables for every new contributor |
| **Named Docker volume** | Data survives `docker compose down`; only removed explicitly with `-v` flag |
| **Adminer service** | Zero-config web UI for database inspection during development; no external tool installation required |

---

## 14. License

This project is licensed under the **MIT License**.

```
MIT License — Copyright (c) 2026

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.
```
