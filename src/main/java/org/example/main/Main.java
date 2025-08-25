package org.example.main;

import org.example.util.DatabaseConnection;

import java.sql.*;

public class Main {
    public static void main(String[] args) {
        String sql = "SELECT * FROM employees";

        try (Connection myConn = DatabaseConnection.getConnection();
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
