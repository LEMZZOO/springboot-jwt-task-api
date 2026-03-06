# Spring Boot Task API

REST API developed with Spring Boot that allows users to manage personal tasks with secure authentication using JWT.

## Features

- User registration and login
- JWT authentication
- CRUD operations for tasks
- User-based task ownership
- API documentation with Swagger/OpenAPI
- Validation and global error handling

## Tech Stack

- Java
- Spring Boot
- Spring Security
- JWT
- JPA / Hibernate
- H2 Database
- Swagger / OpenAPI
- Maven

## API Endpoints

### Authentication

POST /api/auth/register  
POST /api/auth/login

### Tasks

GET /api/tasks  
POST /api/tasks  
PATCH /api/tasks/{id}  
DELETE /api/tasks/{id}

## Authentication

The API uses JWT tokens.

Example:
Authorization: Bearer YOUR_TOKEN


## Running the project

```bash
mvn spring-boot:run

Swagger UI available at:
http://localhost:8080/swagger-ui/index.html

Future Improvements:

PostgreSQL integration

Unit testing

Role-based authorization