package org.example.main;

import org.example.model.Employee;
import org.example.repository.EmployeeRepository;
import org.example.repository.Repository;

import java.sql.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Repository repo = new EmployeeRepository();

        try {
            System.out.println("=== Employees: ");
            List<Employee> employees = repo.findAll();
            employees.forEach(System.out::println);

            System.out.println("=== Update employee 3");
            Employee employee = new Employee(
                    3,
                    "Jaime",
                    "Rodriguez",
                    "Pastor",
                    "user@email.com",
                    100000.00f
            );
            repo.save(employee);

            System.out.println("=== Find employee 3:\n"  + repo.findById(3));

            System.out.println("=== Delete employee 3");
            repo.delete(3);

            System.out.println("=== Employees: ");
            employees = repo.findAll();
            employees.forEach(System.out::println);
        } catch (Exception e) {
            System.out.println("Something went wrong: " + e.getMessage());
        }
    }
}
