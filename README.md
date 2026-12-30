# To-Do RESTful API

A RESTful API built with Java and Spring Boot for managing tasks and users, featuring stateless JWT authentication, role-based authorization (`EMPLOYEE` and `ADMIN`), Dockerized MySQL persistence, and interactive API documentation with Swagger/OpenAPI.

## Features

- **Authentication & Security**
  - User registration and login endpoints (`/api/auth/register`, `/api/auth/login`).
  - Password hashing with Spring Security `PasswordEncoder`.
  - Stateless JWT authentication via custom `JwtAuthFilter`.
  - Role-based authorization using `EMPLOYEE` and `ADMIN` authorities (the first registered user is automatically granted `ADMIN`).
- **Admin Management (`/api/admin`)**
  - List all registered users (`getAllUsers`).
  - Promote a regular user to `ADMIN` (`promoteToAdmin`).
  - Delete non-admin users (`deleteNonAdmin`).
- **Data Persistence**
  - Spring Data JPA with Hibernate.
  - Dockerized MySQL 8.0 database.
- **API Documentation & Error Handling**
  - Interactive Swagger UI / OpenAPI documentation (`/swagger-ui/**`, `/v3/api-docs/**`, `/docs`).
  - Global exception handling (`@ControllerAdvice`) and custom `AuthenticationEntryPoint`.

## Tech Stack

- **Java** & **Spring Boot**
- **Spring Security** & **JWT**
- **Spring Data JPA** / **Hibernate**
- **MySQL 8.0** (Docker)
- **Swagger / OpenAPI**
- **Maven**

## Getting Started

### Prerequisites

- Java JDK installed (17+ or 21+, matching your `pom.xml`)
- Maven
- Docker

### 1. Clone the repository

```bash
git clone [https://github.com/01okada/toDos.git](https://github.com/01okada/toDos.git)
cd toDos
