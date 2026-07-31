# Smart Expense Tracker API

A RESTful API built using **Java Spring Boot** to manage personal expenses. The application allows users to add, view, filter, calculate totals, and delete expenses. Data is stored in memory as per the assignment requirements, so no database setup is needed.

---

## Features

- Add a new expense
- View all expenses
- Filter expenses by category
- Calculate total expenses
- Calculate total expenses by category
- Delete an expense
- Input validation using Jakarta Validation
- Global exception handling
- Swagger/OpenAPI documentation
- Unit tests using JUnit 5 and MockMvc

---

## Tech Stack

- Java 21
- Spring Boot 3.5.4
- Maven
- Spring Web
- Spring Validation
- Swagger / OpenAPI
- JUnit 5
- MockMvc

---

## Requirements

Before running the project, make sure you have:

- Java 21 installed
- Git (optional, for cloning the repository)

No database installation or configuration is required.

---

## Project Structure

```text
expense-tracker
│
├── README.md
├── AI_NOTES.md
├── pom.xml
├── mvnw
├── mvnw.cmd
│
└── src
    ├── main
    │   ├── java
    │   │   └── com.aviral.expense_tracker
    │   │       ├── controller
    │   │       ├── dto
    │   │       ├── exception
    │   │       ├── model
    │   │       ├── repository
    │   │       ├── service
    │   │       └── ExpenseTrackerApplication.java
    │   │
    │   └── resources
    │
    └── test
        └── java
            └── com.aviral.expense_tracker.controller
                └── ExpenseControllerTest.java
```

---

## Clone the Repository

```bash
git clone https://github.com/aviralkaushik412/Diligent-Expense-Tracker-Assessment
cd expense-tracker
```

---

## Run the Application

### Windows (PowerShell)

```powershell
.\mvnw.cmd spring-boot:run
```

### Windows (Command Prompt)

```cmd
mvnw.cmd spring-boot:run
```

### macOS / Linux

```bash
./mvnw spring-boot:run
```

The application will start on:

```
http://localhost:8080
```

---

## Run the Tests

### Windows (PowerShell)

```powershell
.\mvnw.cmd test
```

### Windows (Command Prompt)

```cmd
mvnw.cmd test
```

### macOS / Linux

```bash
./mvnw test
```

---

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/expenses` | Add a new expense |
| GET | `/expenses` | Retrieve all expenses |
| GET | `/expenses?category={category}` | Filter expenses by category |
| GET | `/expenses/total` | Calculate total expenses |
| GET | `/expenses/total?category={category}` | Calculate total expenses for a category |
| DELETE | `/expenses/{id}` | Delete an expense by ID |

---

## Swagger Documentation

After starting the application, open:

```
http://localhost:8080/swagger-ui/index.html
```

Swagger provides interactive documentation for all available endpoints.

---

## Sample Request

**POST** `/expenses`

```json
{
  "title": "Pizza",
  "amount": 500,
  "category": "Food",
  "date": "2026-07-31"
}
```

### Sample Response

```json
{
  "id": 1,
  "title": "Pizza",
  "amount": 500.0,
  "category": "Food",
  "date": "2026-07-31"
}
```

---

## Testing

The project includes unit tests for:

- Adding an expense
- Retrieving all expenses
- Filtering by category
- Calculating total expenses
- Deleting an expense
- Request validation

Tests are implemented using **JUnit 5**, **MockMvc**, and **Mockito**.

---

## Notes

- Expenses are stored **in memory**.
- Restarting the application clears all stored data.
- No database is used, as specified in the assignment requirements.
- Swagger documentation is available after the application starts.
