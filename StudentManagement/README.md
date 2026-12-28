# Student Management System

A RESTful API built with **Java, Spring Boot, Spring Data JPA, Spring Security, JWT, and MySQL** to manage departments, teachers, students, courses, student enrollments, and authentication.

The project follows a layered architecture with DTO-based request and response handling, centralized exception management, input validation, role-based security, and optimized database fetching to address the N+1 query problem.

## Overview

The Student Management System provides a structured backend for managing academic entities and their relationships, secure user registration and authentication via JWT, and interactive API documentation through Swagger / OpenAPI.

It supports CRUD operations for all major entities, department-based student and teacher management, teacher-based course management, and student enrollment with grade tracking.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 17 | Backend programming language |
| Spring Boot | REST API development framework |
| Spring Security & JJWT | Authentication, authorization, and JWT token management |
| Spring Data JPA | Data access and ORM |
| Hibernate | ORM implementation |
| MySQL | Relational database |
| SpringDoc OpenAPI / Swagger | API documentation and UI |
| Lombok | Boilerplate code reduction |
| Maven | Build and dependency management |
| Jakarta Validation | Request validation |

## Key Features

- **Authentication & Authorization**: Secure registration (`/auth/register`) and login (`/auth/login`) using JSON Web Tokens (JWT) and Spring Security.
- **API Documentation**: Integrated Swagger UI (`/swagger-ui.html`) with Bearer token authentication support.
- Full CRUD operations for Departments, Teachers, Students, Courses, and Enrollments.
- Layered architecture using Controller, Service, and Repository layers.
- Common `BaseEntity` with shared `id`, `createdAt`, and `updatedAt` fields using `@MappedSuperclass`.
- Unidirectional `@OneToMany` relationships with `@JoinColumn`.
- Lazy fetching to avoid unnecessary database loading.
- DTO-based request and response handling.
- Dedicated mapper layer for Entity-DTO conversion.
- Entities are never returned directly from REST endpoints.
- N+1 query problem identified using Hibernate SQL logs and reduced using `@BatchSize`.
- Centralized exception handling using `@RestControllerAdvice`.
- Request validation using Jakarta Validation.
- Duplicate enrollment prevention.
- Appropriate HTTP status codes for success and error responses.

## Architecture

The application follows a layered architecture to separate responsibilities and maintainability.

```text
Client (Postman / Swagger / Frontend)
          |
          v
    Security Filter (JWT)
          |
          v
      Controller
          |
          v
       Service
          |
          v
     Repository
          |
          v
   Spring Data JPA
          |
          v
       MySQL
```

### Project Structure

```text
src/main/java/com/example/StudentManagement
│
├── StudentManagementApplication.java
│
├── config
│   └── SwaggerConfig.java
│
├── controller
│   ├── AuthController.java
│   ├── DepartmentController.java
│   ├── TeacherController.java
│   ├── StudentController.java
│   ├── CourseController.java
│   └── EnrollmentController.java
│
├── service
│   ├── AuthService.java
│   ├── JwtService.java
│   ├── DepartmentService.java
│   ├── TeacherService.java
│   ├── StudentService.java
│   ├── CourseService.java
│   └── EnrollmentService.java
│
├── repository
│   ├── UserRepository.java
│   ├── DepartmentRepository.java
│   ├── TeacherRepository.java
│   ├── StudentRepository.java
│   ├── CourseRepository.java
│   └── EnrollmentRepository.java
│
├── entity
│   ├── BaseEntity.java
│   ├── AppUser.java
│   ├── Role.java
│   ├── Department.java
│   ├── Teacher.java
│   ├── Student.java
│   ├── Course.java
│   └── Enrollment.java
│
├── dto
│   ├── LoginRequest.java
│   ├── RegisterRequest.java
│   ├── AuthResponse.java
│   ├── DepartmentRequest.java
│   ├── DepartmentResponse.java
│   ├── TeacherRequest.java
│   ├── TeacherResponse.java
│   ├── StudentRequest.java
│   ├── StudentResponse.java
│   ├── CourseRequest.java
│   ├── CourseResponse.java
│   ├── EnrollmentRequest.java
│   └── EnrollmentResponse.java
│
├── mapper
│   └── Mapper.java
│
├── security
│   ├── SecurityConfig.java
│   └── CustomUserDetailsService.java
│
├── filter
│   └── JwtAuthFilter.java
│
└── exceptions
    ├── GlobalExceptionHandler.java
    ├── ResourceNotFoundException.java
    ├── DuplicateResourceException.java
    ├── ErrorResponse.java
    └── ValidationErrorResponse.java
```

## Database Design

### Entity Relationships

The application uses unidirectional parent-to-child relationships.

| Parent | Child | Relationship |
|---|---|---|
| Department | Teacher | One-to-Many |
| Department | Student | One-to-Many |
| Teacher | Course | One-to-Many |
| Student | Enrollment | One-to-Many |
| Course | Enrollment | One-to-Many |

### Entity Relationship Diagram

```mermaid
erDiagram
    DEPARTMENT ||--o{ TEACHER : manages
    DEPARTMENT ||--o{ STUDENT : contains
    TEACHER ||--o{ COURSE : teaches
    STUDENT ||--o{ ENROLLMENT : registers
    COURSE ||--o{ ENROLLMENT : includes

    DEPARTMENT {
        bigint id PK
        string name
        string hodName
        datetime createdAt
        datetime updatedAt
    }

    TEACHER {
        bigint id PK
        string name
        string email
        string subject
        bigint department_id FK
    }

    STUDENT {
        bigint id PK
        string name
        string email
        bigint department_id FK
    }

    COURSE {
        bigint id PK
        string name
        bigint teacher_id FK
    }

    ENROLLMENT {
        bigint id PK
        bigint student_id FK
        bigint course_id FK
        string grade
    }
```

All entities inherit the common fields `id`, `createdAt`, and `updatedAt` from `BaseEntity`.

### Why a Separate Enrollment Entity?

A student and a course have a many-to-many relationship.

A student can enroll in multiple courses, and a course can have multiple students.

However, the grade belongs to the relationship between a particular student and a particular course, not directly to either entity.

Therefore, a separate `Enrollment` entity stores:

- Student reference
- Course reference
- Grade
- Common audit fields inherited from `BaseEntity`

This design converts the many-to-many relationship into two one-to-many relationships and allows enrollment-specific data to be maintained independently.

## REST API Endpoints

Base URL:

```text
http://localhost:8080
```

### Authentication APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/auth/register` | Register a new user |
| POST | `/auth/login` | Authenticate user and receive JWT token |

### Department APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/departments` | Create a department |
| GET | `/departments` | Get all departments |
| GET | `/departments/{id}` | Get department by ID |
| GET | `/departments/{id}/teachers` | Get teachers in a department |
| GET | `/departments/{id}/students` | Get students in a department |
| PUT | `/departments/{id}` | Update a department |
| DELETE | `/departments/{id}` | Delete a department |

### Teacher APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/departments/{departmentId}/teachers` | Create a teacher in a department |
| GET | `/teachers` | Get all teachers |
| GET | `/teachers/{id}` | Get teacher by ID |
| GET | `/teachers/{id}/courses` | Get courses taught by a teacher |
| PUT | `/teachers/{id}` | Update a teacher |
| DELETE | `/teachers/{id}` | Delete a teacher |

### Student APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/departments/{departmentId}/students` | Create a student in a department |
| GET | `/students` | Get all students |
| GET | `/students/{id}` | Get student by ID |
| GET | `/students/{id}/enrollments` | Get enrollments of a student |
| PUT | `/students/{id}` | Update a student |
| DELETE | `/students/{id}` | Delete a student |

### Course APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/teachers/{teacherId}/courses` | Create a course for a teacher |
| GET | `/courses` | Get all courses |
| GET | `/courses/{id}` | Get course by ID |
| PUT | `/courses/{id}` | Update a course |
| DELETE | `/courses/{id}` | Delete a course |

### Enrollment APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/students/{studentId}/courses/{courseId}/enrollments` | Enroll a student in a course |
| GET | `/enrollments` | Get all enrollments |
| GET | `/enrollments/{id}` | Get enrollment by ID |
| PUT | `/enrollments/{id}/grade?grade=A` | Update enrollment grade |
| DELETE | `/enrollments/{id}` | Delete an enrollment |

## Sample API Requests

### Register a User

**POST** `/auth/register`

Request Body:

```json
{
  "username": "admin",
  "password": "password123",
  "role": "ADMIN"
}
```

### Login

**POST** `/auth/login`

Request Body:

```json
{
  "username": "admin",
  "password": "password123"
}
```

### Create a Department

**POST** `/departments`

Request Body:

```json
{
  "name": "CSE",
  "hodName": "Dr. Khan"
}
```

### Create a Teacher

**POST** `/departments/1/teachers`

Request Body:

```json
{
  "name": "Ayesha",
  "email": "ayesha@example.com",
  "subject": "Java"
}
```

### Enroll a Student in a Course

**POST** `/students/1/courses/1/enrollments`

Request Body:

```json
{
  "grade": "A"
}
```

### Update an Enrollment Grade

**PUT** `/enrollments/1/grade?grade=A`

Updates the grade associated with an existing student-course enrollment.

## Validation and Exception Handling

### Input Validation

Request DTOs use Jakarta Validation annotations to validate incoming data.

Examples:

- `@NotBlank` – Ensures required text fields are not blank
- `@Email` – Validates email format
- `@Positive` – Ensures numeric values are positive

Validation errors are handled centrally rather than individually in every controller.

### Global Exception Handling

The application uses `@RestControllerAdvice` to provide consistent error responses.

| HTTP Status | Scenario |
|---|---|
| 400 Bad Request | Invalid request or validation failure |
| 401 Unauthorized | Missing or invalid JWT token |
| 404 Not Found | Requested entity does not exist |
| 409 Conflict | Duplicate email, duplicate enrollment, or deletion conflict |
| 500 Internal Server Error | Unexpected server-side error |

Example 404 Response:

```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Student not found with id: 999",
  "timestamp": "2026-12-28T16:10:00"
}
```

## Performance Optimization

### Addressing the N+1 Query Problem

The N+1 query problem was identified by inspecting Hibernate SQL logs using:

```properties
spring.jpa.show-sql=true
```

When retrieving parent entities with associated children, repeated database queries can occur while loading related records.

The problem was reduced using Hibernate's `@BatchSize` annotation to batch the loading of related entities and reduce the number of database round trips.

The relationships also use lazy fetching to avoid loading child entities unnecessarily.

## Getting Started

### Prerequisites

Install the following:

- Java 17 or compatible project JDK
- Maven
- MySQL
- Postman or Swagger UI (for API testing)

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/student-management-system.git
```

```bash
cd student-management-system/StudentManagement
```

### 2. Create the Database

Open MySQL and execute:

```sql
CREATE DATABASE studentdb;
```

### 3. Configure Database Credentials

Update `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/studentdb
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Set the `DB_PASSWORD` environment variable to your MySQL password.

On Windows PowerShell:

```powershell
$env:DB_PASSWORD="your_mysql_password"
```

**Do not commit database credentials or passwords to GitHub.**

### 4. Run the Application

```bash
mvn spring-boot:run
```

The application will start at:

```text
http://localhost:8080
```

You can test the REST APIs using Postman or access Swagger UI at:

```text
http://localhost:8080/swagger-ui.html
```

## Author

**Arfa Anjum**

Java | Spring Boot | REST APIs | Spring Security | JWT | Spring Data JPA | MySQL
