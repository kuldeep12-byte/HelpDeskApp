package com.helpdesk.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseHelper {
    private static final String DB_URL = "jdbc:sqlite:helpdesk.db";
    private static Connection connection;

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(DB_URL);
        }
        return connection;
    }

    public static void initializeDatabase() {
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            // Create Users Table
            String createUsersTable = "CREATE TABLE IF NOT EXISTS users (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "username TEXT NOT NULL UNIQUE," +
                    "password TEXT NOT NULL," +
                    "role TEXT NOT NULL DEFAULT 'USER'" +
                    ");";
            stmt.execute(createUsersTable);

            // Create Tickets Table
            String createTicketsTable = "CREATE TABLE IF NOT EXISTS tickets (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "title TEXT NOT NULL," +
                    "description TEXT," +
                    "status TEXT NOT NULL DEFAULT 'OPEN'," +
                    "priority TEXT NOT NULL DEFAULT 'LOW'," +
                    "created_by INTEGER," +
                    "assigned_to INTEGER," +
                    "created_at DATETIME DEFAULT CURRENT_TIMESTAMP," +
                    "FOREIGN KEY(created_by) REFERENCES users(id)," +
                    "FOREIGN KEY(assigned_to) REFERENCES users(id)" +
                    ");";
            stmt.execute(createTicketsTable);

            // Insert default admin if not exists
            String insertAdmin = "INSERT OR IGNORE INTO users (id, username, password, role) VALUES (1, 'admin', 'admin123', 'ADMIN');";
            stmt.execute(insertAdmin);

            System.out.println("Database initialized successfully.");
        } catch (SQLException e) {
            System.err.println("Database initialization error: " + e.getMessage());
        }
    }
}
