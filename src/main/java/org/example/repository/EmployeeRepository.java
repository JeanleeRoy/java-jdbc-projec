package org.example.repository;

import org.example.model.Employee;
import org.example.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository implements Repository<Employee> {
    private Connection getConnection() throws SQLException {
        return DatabaseConnection.getConnection();
    }

    @Override
    public List<Employee> findAll() throws SQLException {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM employees";

        try (Statement stmt = getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                employees.add(createEmployee(rs));
            }
        }

        return employees;
    }

    @Override
    public Employee findById(int id) throws SQLException {
        String sql = "SELECT * FROM employees WHERE id = ?";

        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return createEmployee(rs);
                }
            }
        }

        return null;
    }

    @Override
    public void save(Employee employee) throws SQLException {
        boolean isUpdate = employee.id() != null && employee.id() > 0;

        String sql = isUpdate
                ? "UPDATE employees SET first_name = ?, pa_surname = ?, ma_surname = ?, email = ?, salary = ? WHERE id = ?"
                : "INSERT INTO employees (first_name, pa_surname, ma_surname, email, salary) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setString(1, employee.first_name());
            stmt.setString(2, employee.pa_surname());
            stmt.setString(3, employee.ma_surname());
            stmt.setString(4, employee.email());
            stmt.setFloat(5, employee.salary());
            if (isUpdate) {
                stmt.setInt(6, employee.id());
            }
            stmt.executeUpdate();
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM employees WHERE id = ?";

        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    private Employee createEmployee(ResultSet rs) throws SQLException {
        return new Employee(
                rs.getInt("id"),
                rs.getString("first_name"),
                rs.getString("pa_surname"),
                rs.getString("ma_surname"),
                rs.getString("email"),
                rs.getFloat("salary")
        );
    }
}
