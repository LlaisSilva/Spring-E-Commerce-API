# Spring E-Commerce API

A RESTful e-commerce backend built with **Java 21** and **Spring Boot**, featuring JWT authentication, product management, shopping cart operations, and order management.

## Live Demo

[🚀 **Explore the Live API — Swagger UI**](https://spring-e-commerce-api.onrender.com/swagger-ui/index.html)

[**View Source Code on GitHub**](https://github.com/LlaisSilva/Spring-E-Commerce-API)

> **Hosting notice:** The application is deployed on Render's free tier. After 15 minutes without incoming traffic, the service may spin down. The first request after inactivity can take approximately one minute while the application starts. This is expected behavior.

---

## Overview

This project provides backend functionality for an online store through RESTful APIs.

It focuses on core backend concepts such as authentication, authorization, data persistence, application architecture, and containerized deployment.

The API uses Spring Security and JWT for authentication, PostgreSQL for data persistence, and Spring Data JPA for database operations.

## Features

- **Authentication and Authorization:** User authentication using JWT and Spring Security.
- **Product Management:** API functionality for managing store products.
- **Shopping Cart:** Endpoints for shopping cart operations.
- **Order Management:** Backend functionality for handling customer orders.
- **Database Persistence:** PostgreSQL integration using Spring Data JPA and Hibernate.
- **API Documentation:** Interactive API documentation with Swagger UI.
- **Containerization:** Docker support for building and running the application.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot | Backend framework |
| Spring Security | Authentication and authorization |
| JWT | Token-based authentication |
| Spring Data JPA | Data access and persistence |
| Hibernate | Object-relational mapping (ORM) |
| PostgreSQL | Relational database |
| Maven | Dependency management and build automation |
| Docker | Application containerization |
| Swagger / OpenAPI | API documentation |
| Render | Application hosting |
| Neon | Managed PostgreSQL hosting |

## Architecture

The application follows a layered architecture to separate responsibilities and keep the code organized.

```text
                 Client
                   |
                   v
             REST Controllers
                   |
                   v
              Service Layer
                   |
                   v
             Repository Layer
                   |
                   v
             PostgreSQL DB
```

**Spring Security and JWT** provide authentication and authorization across protected endpoints.

The layered structure separates HTTP request handling, business logic, and database access.

## Exploring the API

The deployed Swagger UI provides an interactive way to explore and test the available endpoints.

You can use it to:

- Browse the available API operations.
- Inspect request parameters and response structures.
- Send HTTP requests directly from your browser.
- Test protected endpoints using JWT authentication.

For endpoints that require authentication, first obtain a valid token through the authentication flow and provide it in Swagger's **Authorize** option.

[**Open Swagger UI**](https://spring-e-commerce-api.onrender.com/swagger-ui/index.html)

## Getting Started

Follow these steps to run the application locally.

### Prerequisites

- Java 21
- Git
- Docker (if you want to run the application in a container)
- A PostgreSQL database

Maven is included through the Maven Wrapper, so a separate Maven installation is not required.

### 1. Clone the repository

```bash
git clone https://github.com/LlaisSilva/Spring-E-Commerce-API.git
```

### 2. Navigate to the project directory

```bash
cd Spring-E-Commerce-API
```

### 3. Configure environment variables

The application requires environment variables for database connectivity and JWT configuration.

| Variable | Description |
|---|---|
| `DB_URL` | PostgreSQL JDBC connection URL |
| `DB_USERNAME` | Database username |
| `DB_PASSWORD` | Database password |
| `JWT_SECRET` | Secret key used for JWT operations |

Example database URL:

```text
jdbc:postgresql://HOST:5432/DATABASE?sslmode=require
```

Configure these variables in your environment before starting the application.

**Windows PowerShell example:**

```powershell
$env:DB_URL="jdbc:postgresql://HOST:5432/DATABASE?sslmode=require"
$env:DB_USERNAME="YOUR_USERNAME"
$env:DB_PASSWORD="YOUR_PASSWORD"
$env:JWT_SECRET="YOUR_SECRET"
```

Replace the example values with your own database credentials and JWT secret.

**Security:** Never commit your `.env` file, database credentials, or JWT secret to the repository.

### 4. Run the application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On Linux or macOS:

```bash
./mvnw spring-boot:run
```

Make sure your PostgreSQL database is available and the required environment variables are configured.

### 5. Access Swagger UI

After the application starts, open:

```text
http://localhost:8080/swagger-ui/index.html
```

## Running with Docker

The project includes a Dockerfile for building and running the application inside a container.

### Build the Docker image

```bash
docker build -t spring-ecommerce-api .
```

### Run the container

If you have configured the required variables in a `.env` file:

```powershell
docker run --rm --name spring-ecommerce-api -p 8080:8080 --env-file .env -e PORT=8080 spring-ecommerce-api
```

The `.env` file must be located in the project directory and contain the required environment variables.

## Deployment

The application is deployed using the following infrastructure:

| Service | Responsibility |
|---|---|
| GitHub | Source code and version control |
| Render | Backend application hosting |
| Neon | Managed PostgreSQL database |

The application uses the port provided by the hosting environment, allowing it to run both locally and in the cloud.

## Author

**Llais Silva**

Computer Engineering Student | Java Backend Development

- [GitHub Profile](https://github.com/LlaisSilva)
- [Project Repository](https://github.com/LlaisSilva/Spring-E-Commerce-API)

---

*Developed as a practical project to build and demonstrate backend development skills with Java and Spring Boot.*
