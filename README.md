# Java Spring Boot - Project Collection

## 📌 Overview
This repository is a comprehensive collection of **Spring Boot** applications demonstrating various backend concepts, ranging from basic Database Connectivity (JDBC) to advanced Object-Relational Mapping (ORM) and Data JPA. These projects serve as a learning roadmap for mastering Spring Boot development.

---

## 🛠️ Core Technologies Used
*   **Language:** Java 17+
*   **Framework:** Spring Boot 3.x
*   **Data Access:** Spring Data JPA (Hibernate), Spring JDBC
*   **Database:** MySQL / H2 (In-memory)
*   **Build Tool:** Maven

---

## 📂 Repository Structure
Each folder represents a standalone Spring Boot project focusing on a specific technology stack:

*   **`EmployeeManagementMapping`**: Implementation of Entity Relationships including `@OneToOne`, `@OneToMany`, and `@ManyToMany`.
*   **`EmployeeManagementSpringBootJDBC`**: Demonstrates standard database operations using `JdbcTemplate` for direct SQL control.
*   **`EmployeeManagementSpringBootJDBCJPA`**: A comparative project showing how to transition from JDBC to JPA for cleaner code.
*   **`EmployeeManagementSpringBootNativeQueryJDBCJPA`**: Shows how to execute complex **Native SQL Queries** within a JPA environment for performance optimization.
*   **`StudentManagementJDBC`**: A student record management system focusing on core CRUD logic using Spring JDBC.

---

## 📋 Prerequisites
Before running any of these projects, ensure you have the following installed:

*   **JDK 17 or higher**: [Download here](https://www.oracle.com).
*   **IDE**: [Eclipse IDE](https://www.eclipse.org) (with Spring Tools 4 plugin) or IntelliJ IDEA.
*   **Database**: [MySQL Server](https://dev.mysql.com) and [MySQL Workbench](https://dev.mysql.com).
*   **Lombok**: If projects use `@Data` annotations, ensure the [Lombok Jar](https://projectlombok.org) is installed in your Eclipse IDE.

---

## 🚀 Key Features Demonstrated
1.  **Full CRUD Operations**: Create, Read, Update, and Delete logic for Employee and Student entities.
2.  **Advanced Mapping**: Handling complex table relationships in relational databases.
3.  **Dynamic Querying**: Utilizing JPQL and Native SQL for custom data retrieval.
4.  **Application Layering**: Strict separation between Controller, Service, and Repository layers.

---

## ⚙️ How to Setup & Run
To run any specific project locally:

1.  **Clone the Repository**:
    ```bash
    git clone https://github.com/NainPrajapati/Java-Spring-Boot
    ```
2.  **Import into Eclipse**:
    *   Open Eclipse > **File** > **Import**.
    *   Select **Maven** > **Existing Maven Projects**.
    *   Browse to the specific folder (e.g., `EmployeeManagementMapping`) and finish.
3.  **Database Configuration**:
    *   Open `src/main/resources/application.properties`.
    *   Update the `spring.datasource.url`, `username`, and `password` to match your local MySQL settings.
4.  **Run the Application**:
    *   Right-click on the `MainApplication.java` file > **Run As** > **Java Application**.

---

## 👤 Author
**Nain Prajapati**  
[GitHub Profile](https://github.com/NainPrajapati)

---
*Created for educational purposes and Spring Boot documentation.*
