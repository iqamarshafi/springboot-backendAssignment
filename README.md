# Spring Boot & Hibernate Employee Management CRUD Application

A RESTful web application built with Spring Boot, Spring Data JPA, and Hibernate ORM for managing employee records in a MySQL database. This project satisfies all requirements for **Spring Boot Assignment - Question 6**.

---

## 📌 Features & Assignment Requirements

* **Create (POST):** Add new employee records with name, department, and salary.
* **Read (GET):** Retrieve all employee records or fetch a single employee by ID.
* **Update (PUT):** Modify employee details based on their unique Employee ID.
* **Delete (DELETE):** Remove an employee record from the database by Employee ID.
* **Layered Architecture:** Implemented using Entity, Repository, Service, and Controller layers.
* **Data Access:** Utilizes Spring Data JPA and Hibernate ORM.
* **Database Integration:** Connects to MySQL (`employee_management` database).

---

## 🛠️ Tech Stack

* **Framework:** Spring Boot 3.x / 4.x
* **Language:** Java 25 
* **ORM:** Hibernate / Spring Data JPA
* **Database:** MySQL 8.0+
* **Build Tool:** Gradle / Maven
* **IDE:** Spring Tools for Eclipse (STS)

---

## 📁 Project Structure

```text
springbootAssignment/
└── src/main/java/com/assignment/springboot/
    ├── SpringbootAssignmentApplication.java  # Main Application Entry Point
    ├── controller/
    │   └── EmployeeController.java           # REST API Endpoints
    ├── model/
    │   └── Employee.java                     # JPA Entity
    ├── repository/
    │   └── EmployeeRepository.java           # Spring Data JPA Repository
    └── service/
        └── EmployeeService.java              # Business Logic Layer
