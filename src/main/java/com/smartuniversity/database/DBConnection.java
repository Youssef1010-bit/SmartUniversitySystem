
package com.smartuniversity.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // SQL Server connection settings
    private static final String URL =
            "jdbc:sqlserver://localhost:1433;" +
                    "databaseName=SmartUniversityDB;" +
                    "encrypt=true;" +
                    "trustServerCertificate=true;" +
                    "integratedSecurity=true";

    // Get database connection
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    // Test database connection
    public static void main(String[] args) {

        try (Connection connection = getConnection()) {

            System.out.println("Connected to SmartUniversityDB successfully!");

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            e.printStackTrace();

        }
    }
}
