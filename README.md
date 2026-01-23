# Student Management System (SMS)

## Overview
The **Student Management System (SMS)** is a Spring Boot–based RESTful application designed to manage students and courses with a many-to-many enrollment relationship. The system supports creating students and courses, enrolling students into courses, and querying enrollment data efficiently.

## Features
- Create and manage **Student** entities  
- Create and manage **Course** entities  
- Enroll students in multiple courses  
- Many-to-many relationship using a join table  
- RESTful API design with JSON request/response  
- PostgreSQL database integration  

## Technology Stack
- **Java 17**
- **Spring Boot**
- **Spring Data JPA (Hibernate)**
- **PostgreSQL**
- **Maven**
- **Jackson**

## Project Structure
src/main/java/com/example/sms
├── controller    # REST controllers
├── model         # JPA entities (Student, Course)
├── repository    # Spring Data JPA repositories
├── service       # Business logic
└── SmsApplication.java


## Database Design
- **Student ↔ Course**: Many-to-Many relationship  
- Join table: `student_courses`

## API Endpoints (Sample)
| Method | Endpoint | Description |
|------|---------|-------------|
| POST | `/api/students` | Create a new student |
| POST | `/api/courses` | Create a new course |
| POST | `/api/students/{studentId}/courses/{courseId}` | Enroll student in course |
| GET  | `/api/students` | Retrieve all students |

## Running the Application

### Prerequisites
- Java 17 or higher  
- Maven  
- PostgreSQL  

### Steps
1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd sms
   ```
2. Configure database credentials in application.properties:
   ``` java 
   spring.datasource.url=jdbc:postgresql://localhost:5432/sms
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   spring.jpa.hibernate.ddl-auto=update
   ```
3.	Run the application:
   ``` java
   mvn clean spring-boot:run
   ```
4.	The application will be available at:
   ``` 
   http://localhost:8080
   ```
## Testing the API
	•	Use Postman or any REST client
	•	Send JSON requests to create students and courses
	•	Test enrollment endpoints to verify relationships

