package org.example.util;

import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static Connection dbConn;

    public static Connection getConnection() throws SQLException {
        if (dbConn != null) {
            return dbConn;
        }

        Dotenv dotenv = Dotenv.load();

        String urlConn = "jdbc:mysql://localhost:3306/project";
        String dbUser = dotenv.get("DB_USER");
        String dbPassword = dotenv.get("DB_PASSWORD");

        dbConn = DriverManager.getConnection(urlConn, dbUser, dbPassword);

        return dbConn;
    }
}
