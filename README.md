# 🏨 Hotel Reservation System (HRS)

[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/UNm3yVvl)
![Java](https://img.shields.io/badge/Java-17-orange.svg)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3-brightgreen.svg)
![MariaDB](https://img.shields.io/badge/Database-MariaDB%20%2F%20MySQL-blue.svg)

## 📖 Project Overview

This project is a **Hotel/Reservation Management System (HRS)** built using Spring Boot. It provides a set of robust REST APIs for managing persons (customers) and their hotel reservations, including advanced date and location filtering capabilities.

## 🛠️ Technologies Used

- **Core:** Java 17, Spring Boot 3
- **Data:** Spring Data JPA, MariaDB / MySQL (via XAMPP)
- **Security:** Spring Security
- **Build Tool:** Maven
- **Frontend Integration:** JavaScript

## 🧱 Project Structure

The backend architecture follows a standard Spring Boot layer pattern:

- `controllers/` → REST API endpoints and routing
- `services/` → Core business logic and validation
- `repositories/` → Database access layer (JPA Repositories)
- `entities/` → Database models (`Person`, `Reservation`)
- `security/` → Spring Security configurations and rules

---

## 🚀 API Reference

### 👤 Person API

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/persons` | Retrieve all persons |
| `GET` | `/api/persons?city={city}` | Retrieve persons filtered by a specific city |

### 🏨 Reservation API

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/reservations` | Retrieve all reservations |
| `GET` | `/api/reservations?startDate=YYYY-MM-DD&endDate=YYYY-MM-DD&valid=true\|false` | Retrieve reservations with specific filters |
| `POST` | `/api/reservations?pid={personId}` | Create a new reservation for a specific person |
| `PUT` | `/api/reservations/{id}` | Update an existing reservation |
| `DELETE`| `/api/reservations/{id}` | Delete a reservation by its ID |

---

## 🔐 Security

**Spring Security** is enabled in this project. The API endpoints are secured based on the rules defined in the `SecurityConfig` file. Ensure you provide the appropriate authentication credentials when accessing protected routes.

---

## ⚙️ How to Run the Project

1. **Start Database Server:** Open XAMPP and start the **MySQL** module.
2. **Setup Database:** Create the necessary database in MySQL (if it is not configured to auto-create via Hibernate/Spring JPA).
3. **Run the Application:**
   Open your terminal in the project root directory and execute:
   ```bash
   mvn spring-boot:run
   ```
4. **Access the API:** The backend runs locally on:
   ```text
   http://localhost:8080
   ```

---

## ⚠️ Notes & Known Issues

> - **Date Filtering:** Date filtering uses `LocalDate` and strictly requires the **ISO format** (`yyyy-MM-dd`).
> - **Query Parameters:** Query parameters in the GET requests are optional and are gracefully handled via `@RequestParam`.
> - **Empty Results:** If a query yields no results, the API correctly returns an `HTTP 204 NO CONTENT` status instead of throwing an error.

---

## 👨‍💻 Author

**Michaella Bratsa**  
*Assignment developed as part of the **EPL425** course.*
