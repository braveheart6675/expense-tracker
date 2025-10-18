# 💰 Expense Tracker (Spring Boot + JWT + Docker)

A full-featured **Expense Tracking API** built with **Spring Boot**, **JWT authentication**, **Docker**, and **Swagger (OpenAPI)** documentation.  
It allows users to manage their expenses, budgets, and categories with powerful filtering and reporting features.

---

## 🚀 Features

✅ **User Authentication (JWT)**
- Secure login and registration
- Role-based access (USER / ADMIN)
- Token validation and refresh

✅ **Expense Management**
- CRUD operations for expenses
- Filtering by category, date, and amount
- Monthly reports and summaries

✅ **Budget Management**
- Set monthly or overall budget limits
- Alerts when exceeding the budget

✅ **Category Management**
- CRUD operations for expense categories
- Default categories (e.g. Food, Transport, Shopping)

✅ **Reporting**
- Generate monthly expense summaries
- View total spending per category

✅ **Testing**
- Unit tests for services
- Integration tests for controllers

✅ **Dockerized Deployment**
- Includes `Dockerfile` and `docker-compose.yml`
- Runs application + database easily in containers

✅ **Swagger Documentation**
- Interactive API documentation
- Easy testing of all endpoints

---

## 🏗️ Project Structure

expense-tracker/
│
├── src/
│   ├── main/
│   │   ├── java/com/expensetracker/
│   │   │   ├── api/                     ← Presentation Layer (Controllers)
│   │   │   │   ├── controller/
│   │   │   │   │   ├── AuthController.java
│   │   │   │   │   ├── ExpenseController.java
│   │   │   │   │   ├── BudgetController.java
│   │   │   │   │   └── CategoryController.java
│   │   │   │   └── filter/JwtAuthenticationFilter.java
│   │   │   │
│   │   │   ├── security/                ← Security & JWT
│   │   │   │   ├── JwtTokenProvider.java
│   │   │   │   ├── SecurityConfig.java
│   │   │   │   └── CustomUserDetailsService.java
│   │   │   │
│   │   │   ├── domain/                  ← Entities & Repositories
│   │   │   │   ├── entity/
│   │   │   │   │   ├── User.java
│   │   │   │   │   ├── Expense.java
│   │   │   │   │   ├── Category.java
│   │   │   │   │   └── Budget.java
│   │   │   │   └── repository/
│   │   │   │       ├── UserRepository.java
│   │   │   │       ├── ExpenseRepository.java
│   │   │   │       ├── CategoryRepository.java
│   │   │   │       └── BudgetRepository.java
│   │   │   │
│   │   │   ├── service/                 ← Business Logic
│   │   │   │   ├── core/
│   │   │   │   │   ├── UserService.java
│   │   │   │   │   ├── ExpenseService.java
│   │   │   │   │   ├── BudgetService.java
│   │   │   │   │   └── impl/
│   │   │   │   │       ├── UserServiceImpl.java
│   │   │   │   │       ├── ExpenseServiceImpl.java
│   │   │   │   │       └── BudgetServiceImpl.java
│   │   │   │   └── dto/
│   │   │   │       ├── ExpenseDTO.java
│   │   │   │       ├── CategoryDTO.java
│   │   │   │       ├── BudgetDTO.java
│   │   │   │       └── MonthlyReportDTO.java
│   │   │   │
│   │   │   └── common/
│   │   │       ├── ApiResponse.java
│   │   │       └── ExceptionHandlerAdvice.java
│   │   │
│   │   └── resources/
│   │       ├── application.yml
│   │       ├── application-docker.yml
│   │       └── data.sql (optional default categories)
│   │
│   └── test/
│       ├── api/controller/
│       │   ├── AuthControllerTest.java
│       │   ├── ExpenseControllerTest.java
│       │   └── BudgetControllerTest.java
│       └── service/core/
│           ├── ExpenseServiceImplTest.java
│           └── BudgetServiceTest.java
│
├── pom.xml
├── Dockerfile
└── docker-compose.yml



---

## 🔐 Security Layer

| Component | Description |
|------------|-------------|
| `SecurityConfig` | Configures Spring Security and JWT filters |
| `JwtTokenProvider` | Generates and validates JWT tokens |
| `JwtAuthenticationFilter` | Extracts tokens from HTTP headers |
| `CustomUserDetailsService` | Loads user details from the database |

---

## 📊 Main Components

### 🧍‍♂️ Authentication
- **AuthController** → Handles user registration and login
- **UserService** → Manages user logic
- **UserRepository** → Handles database operations

### 💸 Expense Management
- **ExpenseController** → CRUD + filtering endpoints
- **ExpenseService** → Business logic for expenses
- **ExpenseRepository** → Custom queries for user expenses
- **ExpenseDTO** → Data transfer model

### 💰 Budget Management
- **BudgetController** → Manage user budgets
- **BudgetService** → Logic for limits and alerts
- **BudgetServiceTest** → Unit tests for validation

### 🏷 Category Management
- **CategoryController** → CRUD for categories
- **CategoryDTO** → Category transfer object

### 📅 Monthly Reports
- **MonthlyReportDTO** → Represents monthly spending summary
- `getMonthlyReport(username, year)` → Aggregates total expenses per month

---

## 🧪 Testing

| Test | Description |
|------|-------------|
| `AuthControllerTest` | Tests registration and JWT login |
| `ExpenseControllerTest` | Tests CRUD + filters |
| `ExpenseServiceImplTest` | Validates expense logic |
| `BudgetServiceTest` | Tests budget limits and alerts |

---

## 🐳 Running with Docker

### 1️⃣ Build the Docker image
```bash
docker build -t expense-tracker .

2️⃣ Run with Docker Compose

docker compose up


Access the application

API Base URL: http://localhost:8081/api

Swagger UI: http://localhost:8081/swagger-ui.html



| File                     | Description                              |
| ------------------------ | ---------------------------------------- |
| `application.yml`        | Local development config                 |
| `application-docker.yml` | Docker environment (DB connection, etc.) |
| `data.sql`               | (Optional) Seeds default categories      |


Swagger Documentation

Swagger UI is automatically enabled when the app runs.
You can explore all API endpoints and test them interactively:

👉 http://localhost:8080/swagger-ui.html


Tech Stack

Java 21

Spring Boot 3.4

Spring Security + JWT

Spring Data JPA (Hibernate)

PostgreSQL / MySQL (via Docker)

Lombok

Swagger (OpenAPI 3)

JUnit 5 + Mockito

Docker & Docker Compose

🧑‍💻 Author

Arman Sadeghian
GitHub: @braveheart6675

