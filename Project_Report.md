# Project Report: Helpdesk / Issue Tracking Application

## 1. Introduction
The Helpdesk / Issue Tracking Application is a centralized platform designed to facilitate user support by allowing users to log tickets and tracking agents or admins to resolve them efficiently. This particular implementation serves as an academic or foundational project to demonstrate Advanced Java concepts, specifically emphasizing **Java Swing (GUI)** and **Java Database Connectivity (JDBC)**.

## 2. Technology Stack & Concepts Used
- **Language:** Java (JDK 11+)
- **Presentation Layer (GUI):** Java Swing (`JFrame`, `JPanel`, `JTable`, etc.)
- **Database Layer:** Embedded SQLite Database. Chosen for its zero-configuration prerequisite, allowing the codebase to be immediately runnable out-of-the-box.
- **Database API:** JDBC API (`java.sql.Connection`, `PreparedStatement`, `ResultSet`).
- **Build Tool:** Apache Maven.

### Advanced Java Concepts Applied:
1. **DAO (Data Access Object) Pattern:** An architectural pattern that separates data persistence logic into a separate layer, allowing the Swing UI components to be decoupled from the raw SQL queries.
2. **Prepared Statements:** Prevents SQL injection and allows dynamic querying by parameterizing the input.
3. **Event-Driven Programming:** Handling user actions in the GUI via implementation of `ActionListeners`.
4. **Embedded Resource Building:** Generating a unified Uber-JAR containing all dependencies via the Maven Shade plugin so the program can be executed on any machine seamlessly.

## 3. System Architecture
The codebase strictly follows a three-layered architecture:

1. **Model (`com.helpdesk.model`):** Plain Old Java Objects (POJOs) defining `User` and `Ticket`. These objects mirror the database entities.
2. **Data Access (`com.helpdesk.dao`):** Contains `DatabaseHelper` which manages schema provisioning and connection pooling. The `UserDAO` and `TicketDAO` encapsulate all CRUD (Create, Read, Update, Delete) methods.
3. **UI (`com.helpdesk.ui`):** The graphical interface. Contains `MainFrame` (handles layout switching), `LoginPanel` for authentication, and `DashboardPanel` and `TicketDialog` for interactive displays.

## 4. Database Schema
The SQLite database stores information in two related tables:

**Table `users`:**
- `id` (INTEGER, Primary Key, Auto Increment)
- `username` (TEXT, Unique)
- `password` (TEXT)
- `role` (TEXT) - `ADMIN` or `USER`

**Table `tickets`:**
- `id` (INTEGER, Primary Key, Auto Increment)
- `title` (TEXT)
- `description` (TEXT)
- `status` (TEXT) - Tracks progress (`OPEN`, `IN_PROGRESS`, `RESOLVED`)
- `priority` (TEXT) - Tracks urgency (`LOW`, `MEDIUM`, `HIGH`)
- `created_by` (INTEGER) - Foreign key to `users(id)`
- `assigned_to` (INTEGER) - Foreign key to `users(id)`

## 5. Conclusion
This project successfully fulfills the requirements of constructing a robust Helpdesk application utilizing core and advanced Java methodologies. The inclusion of JDBC via DAO pattern ensures database operations are modular, while the use of Maven ensures the project avoids manual dependency management, ensuring it maintains a "fully runnable" state immediately upon cloning.
