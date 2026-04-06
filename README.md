# Helpdesk / Issue Tracking Application

A complete, runnable Helpdesk system built with **Java Swing** and **JDBC**, utilizing an embedded **SQLite Database**. This project demonstrates Advanced Java concepts such as Object-Oriented Design, Data Access Objects (DAO), GUI construction, and JDBC.

## Features

- **Authentication:** Login system with role-based access.
- **Embedded Database:** Uses SQLite; no external server installation required.
- **Ticket Management:** Users can create tickets with priorities, descriptions, and titles.
- **Agent Dashboard:** Admins and Agents can view all tickets, claim them, and alter their statuses.
- **User Dashboard:** Standard users can only view and manage their own tickets.

## Default Credentials

The database boots with a default `admin` user on the first run.
- **Username:** `admin`
- **Password:** `admin123`

## Requirements

- **Java JDK 11** or newer.
- **Maven** (Optional: you can also compile manually if you have the JDBC jar, but Maven is recommended).

## How to Compile and Run

### Using Maven (Recommended)

1. Open your terminal and navigate to the `HelpdeskApp` directory.
2. Run the following command to build the project and create an executable JAR containing all dependencies:
   ```bash
   mvn clean package
   ```
3. Once the build succeeds, run the application using the shaded JAR created in the `target` folder:
   ```bash
   java -jar target/HelpdeskApp-1.0-SNAPSHOT.jar
   ```

### Without Maven (Manual Compilation)

If you don't use Maven, ensure the `sqlite-jdbc-3.45.1.0.jar` is in your classpath. Compile all `.java` files in the src directory and run `com.helpdesk.Main`.

## Architecture Note
This project cleanly separates concerns into:
- `com.helpdesk.model` (Data Models)
- `com.helpdesk.dao` (Data Access via JDBC)
- `com.helpdesk.ui` (Swing Views)
