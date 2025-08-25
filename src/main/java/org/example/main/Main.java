package org.example.main;

import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {
        Dotenv dotenv = Dotenv.load();
        String dbUser = dotenv.get("DB_USER");
        String dbPassword = dotenv.get("DB_PASSWORD");

        Connection myConn;
        Statement myStamt;
        ResultSet myRes;

        try {
            myConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/project", dbUser, dbPassword);
            myStamt = myConn.createStatement();
            myRes = myStamt.executeQuery("Select * from employees");

            while (myRes.next()) {
                System.out.println(myRes.getString("first_name") + " " + myRes.getString("pa_surname"));
            }
        } catch (Exception e) {
            // e.printStackTrace();
            System.out.println("Algo salio mal: " + e.getMessage());
        }
    }
}
