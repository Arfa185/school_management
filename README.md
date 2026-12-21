Student Management System

A REST API built with Spring Boot to manage departments, teachers, students, courses and enrollments.

Tech Stack
Java, Spring Boot
Spring Data JPA (Hibernate)
MySQL
Lombok
Maven
Features
Full CRUD for Department, Teacher, Student, Course and Enrollment
Common BaseEntity (id, createdAt, updatedAt) shared by all entities using @MappedSuperclass
Layered architecture: Controller, Service, Repository
Unidirectional @OneToMany relationships with LAZY fetching (parent to child)
DTOs (request and response records) with a mapper, so entities are never returned directly
N+1 query problem identified with show-sql and reduced using @BatchSize
Global exception handling with @RestControllerAdvice (404, 409, 400)
Input validation with Jakarta Validation (@NotBlank, @Email, @Positive)
Duplicate enrollment check (a student cannot enroll in the same course twice)
ER Diagram
has
has
teaches
has
has
DEPARTMENT
bigint
id
PK
string
name
string
hod_name
TEACHER
bigint
id
PK
string
name
string
email
string
subject
bigint
department_id
FK
STUDENT
bigint
id
PK
string
name
string
email
string
roll_no
bigint
department_id
FK
COURSE
bigint
id
PK
string
title
string
code
int
credits
bigint
teacher_id
FK
ENROLLMENT
bigint
id
PK
string
grade
bigint
student_id
FK
bigint
course_id
FK

Every table also has created_at and updated_at columns, inherited from BaseEntity.

Why a separate Enrollment entity?

Student and Course have a many-to-many relationship. The grade belongs to the combination of a student and a course, so it cannot live in either table. A separate Enrollment entity holds both foreign keys and the grade.

Relationships
Parent	Child	Type
Department	Teacher	One-to-many
Department	Student	One-to-many
Teacher	Course	One-to-many
Student	Enrollment	One-to-many
Course	Enrollment	One-to-many

Relationships are unidirectional (parent to child). The foreign key column is defined from the parent side using @OneToMany with @JoinColumn.

API Endpoints

The parent's id goes in the URL, and the child's own fields go in the request body.

Department
Method	URL	Description
POST	/departments	Create a department
GET	/departments	Get all departments
GET	/departments/{id}	Get a department
GET	/departments/{id}/teachers	Get teachers of a department
GET	/departments/{id}/students	Get students of a department
PUT	/departments/{id}	Update a department
DELETE	/departments/{id}	Delete a department
Teacher
Method	URL	Description
POST	/departments/{departmentId}/teachers	Create a teacher in a department
GET	/teachers	Get all teachers
GET	/teachers/{id}	Get a teacher
GET	/teachers/{id}/courses	Get courses of a teacher
PUT	/teachers/{id}	Update a teacher
DELETE	/teachers/{id}	Delete a teacher
Student
Method	URL	Description
POST	/departments/{departmentId}/students	Create a student in a department
GET	/students	Get all students
GET	/students/{id}	Get a student
GET	/students/{id}/enrollments	Get enrollments of a student
PUT	/students/{id}	Update a student
DELETE	/students/{id}	Delete a student
Course
Method	URL	Description
POST	/teachers/{teacherId}/courses	Create a course for a teacher
GET	/courses	Get all courses
GET	/courses/{id}	Get a course
PUT	/courses/{id}	Update a course
DELETE	/courses/{id}	Delete a course
Enrollment
Method	URL	Description
POST	/students/{studentId}/courses/{courseId}/enrollments	Enroll a student in a course
GET	/enrollments	Get all enrollments
GET	/enrollments/{id}	Get an enrollment
PUT	/enrollments/{id}/grade?grade=A	Update the grade
DELETE	/enrollments/{id}	Delete an enrollment
Sample Requests

Create a department:

json
POST /departments
{
  "name": "CSE",
  "hodName": "Dr. Khan"
}

Create a teacher in department 1:

json
POST /departments/1/teachers
{
  "name": "Ayesha",
  "email": "ayesha@example.com",
  "subject": "Java"
}

Enroll student 1 in course 1:

json
POST /students/1/courses/1/enrollments
{
  "grade": "A"
}
Error responses
Status	When
400	Validation failed (blank name, invalid email)
404	Record not found
409	Duplicate email, duplicate enrollment, or record linked to other records

Example (404):

json
{
  "status": 404,
  "error": "Not Found",
  "message": "Student not found with id: 999",
  "timestamp": "2026-12-21T16:10:00"
}
Project Structure
src/main/java/com/anjum/studentmanagement
 ├── StudentManagementApplication.java
 ├── controller
 ├── service
 ├── repository
 ├── entity
 ├── dto
 ├── mapper
 └── exception
How to Run
Install Java, Maven and MySQL.
Create the database:
sql
CREATE DATABASE studentdb;
Set your database details in src/main/resources/application.properties:
properties
spring.datasource.url=jdbc:mysql://localhost:3306/studentdb
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update

Set the DB_PASSWORD environment variable to your MySQL password. Do not commit passwords to Git.

Run the application:
bash
mvn spring-boot:run
The API is available at http://localhost:8080.
Planned Improvements
Swagger / OpenAPI documentation
Pagination and sorting
Unit tests (JUnit and Mockito)
Unique constraint on (student_id, course_id) in the enrollment table
Docker and Docker Compose
CI with GitHub Actions
Deployment
Author

Arfa Anjum
