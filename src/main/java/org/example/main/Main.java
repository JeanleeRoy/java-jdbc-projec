package org.example.main;

import io.github.cdimascio.dotenv.Dotenv;

import java.sql.*;

public class Main {
    public static void main(String[] args) {
        Dotenv dotenv = Dotenv.load();
        String dbUser = dotenv.get("DB_USER");
        String dbPassword = dotenv.get("DB_PASSWORD");
        String urlConn = "jdbc:mysql://localhost:3306/project";

        String sql = "SELECT * FROM employees";

        try (Connection myConn = DriverManager.getConnection(urlConn, dbUser, dbPassword);
             Statement myStamt = myConn.createStatement();
             ResultSet myRes = myStamt.executeQuery(sql)) {
            while (myRes.next()) {
                System.out.println(myRes.getString("first_name") + " " + myRes.getString("pa_surname"));
            }
        } catch (Exception e) {
            // e.printStackTrace();
            System.out.println("Algo salio mal: " + e.getMessage());
        }
    }
}
