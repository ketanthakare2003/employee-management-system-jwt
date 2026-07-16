# Employee Management System

A beginner-friendly Spring Boot 3.x REST API project for managing employee records, complete with JWT Authentication, MySQL Database persistence, Pagination, and Sorting.

## Tech Stack
- **Java 17**
- **Spring Boot 3.3.1**
- **Spring Data JPA (Hibernate)**
- **Spring Security (JWT Authentication)**
- **MySQL Database**
- **Maven**
- **Lombok**
- **Validation**

---

## Project Structure
```text
com.ketan.ems
│
├── config
│   └── SecurityConfig.java
│
├── controller
│   ├── AuthController.java
│   └── EmployeeController.java
│
├── dto
│   ├── AuthResponse.java
│   ├── EmployeeDto.java
│   ├── LoginRequest.java
│   └── RegisterRequest.java
│
├── entity
│   ├── Employee.java
│   └── User.java
│
├── repository
│   ├── EmployeeRepository.java
│   └── UserRepository.java
│
├── security
│   ├── CustomUserDetailsService.java
│   └── JwtFilter.java
│
├── service
│   ├── AuthService.java
│   ├── EmployeeService.java
│   └── impl
│       ├── AuthServiceImpl.java
│       └── EmployeeServiceImpl.java
│
├── util
│   └── JwtUtil.java
│
└── EmployeeManagementApplication.java
```

---

## Database Configuration
1. Open your MySQL client and create a database named `employee_db`:
   ```sql
   CREATE DATABASE employee_db;
   ```
2. Configure your database username and password in `src/main/resources/application.properties` if they are different from:
   ```properties
   spring.datasource.username=root
   spring.datasource.password=root
   ```
3. Hibernate will automatically create/update tables upon application startup because of:
   ```properties
   spring.jpa.hibernate.ddl-auto=update
   ```

---

## Run Instructions
Compile and run the application using Maven:
```bash
mvn clean package
mvn spring-boot:run
```
The application starts on port `8080`.

---

## API Endpoints

### 1. User Authentication (Public)
* **Register**: `POST /api/auth/register`
  * Request Body:
    ```json
    {
      "email": "admin@ems.com",
      "password": "admin123"
    }
    ```
* **Login**: `POST /api/auth/login`
  * Request Body:
    ```json
    {
      "email": "admin@ems.com",
      "password": "admin123"
    }
    ```
  * Returns JSON containing the JWT token.

### 2. Employee CRUD (Secured - Bearer Token Required)
* **Create Employee**: `POST /api/employees`
  * Request Body:
    ```json
    {
      "name": "John Doe",
      "email": "john.doe@ems.com",
      "department": "IT",
      "position": "Developer",
      "salary": 65000.0,
      "dateOfJoining": "2024-03-15"
    }
    ```
* **Update Employee**: `PUT /api/employees/{id}`
  * Request Body:
    ```json
    {
      "name": "John Smith",
      "email": "john.doe@ems.com",
      "department": "IT",
      "position": "Senior Developer",
      "salary": 80000.0,
      "dateOfJoining": "2024-03-15"
    }
    ```
* **Delete Employee**: `DELETE /api/employees/{id}`
* **Get Employee by ID**: `GET /api/employees/{id}`
* **Get All Employees (with Paging and Sorting)**: `GET /api/employees`
  * Request Parameters:
    * `page` (default: 0)
    * `size` (default: 5)
    * `sortBy` (default: id)
    * `direction` (default: asc)
  * Example: `/api/employees?page=0&size=5&sortBy=name&direction=asc`
