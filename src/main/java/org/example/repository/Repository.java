package org.example.repository;

import org.example.model.Employee;

import java.sql.SQLException;
import java.util.List;

public interface Repository {
    List<Employee> findAll() throws SQLException;

    Employee findById(int id) throws SQLException;

    void save(Employee employee);

    void update(Employee employee);

    void delete(int id);
}
