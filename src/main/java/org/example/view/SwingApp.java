package org.example.view;

import org.example.model.Employee;
import org.example.repository.Repository;
import org.example.repository.EmployeeRepository;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class SwingApp extends JFrame {

    private final Repository<Employee> employeeRepository;
    private final JTable employeeTable;

    public SwingApp() {
        // Configure the window
        setTitle("Employee Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 230);

        // Create a table to display employees
        employeeTable = new JTable();
        JScrollPane scrollPane = new JScrollPane(employeeTable);
        add(scrollPane, BorderLayout.CENTER);

        // Create buttons for actions
        JButton addButton = new JButton("Add");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");

        // Configure the button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // Set button styles
        addButton.setBackground(new Color(46, 204, 113));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);

        updateButton.setBackground(new Color(52, 152, 219));
        updateButton.setForeground(Color.WHITE);
        updateButton.setFocusPainted(false);

        deleteButton.setBackground(new Color(231, 76, 60));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFocusPainted(false);

        // Create the Repository object to access the database
        employeeRepository = new EmployeeRepository();

        // Load initial employees into the table
        refreshEmployeeTable();

        // Add ActionListeners for buttons
        addButton.addActionListener(e -> {
            try {
                addEmployee();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
        });

        updateButton.addActionListener(e -> updateEmployee());

        deleteButton.addActionListener(e -> deleteEmployee());
    }

    private void refreshEmployeeTable() {
        // Get the updated list of employees from the database
        try {
            List<Employee> employees = employeeRepository.findAll();

            // Create a table model and set employee data
            DefaultTableModel model = getDefaultTableModel(employees);

            // Apply the updated model to the table
            employeeTable.setModel(model);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error fetching employees from the database", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static DefaultTableModel getDefaultTableModel(List<Employee> employees) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("First Name");
        model.addColumn("Last Name (Father)");
        model.addColumn("Last Name (Mother)");
        model.addColumn("Email");
        model.addColumn("Salary");

        for (Employee employee : employees) {
            Object[] rowData = {
                    employee.id(),
                    employee.first_name(),
                    employee.pa_surname(),
                    employee.ma_surname(),
                    employee.email(),
                    employee.salary()
            };
            model.addRow(rowData);
        }

        return model;
    }

    private void addEmployee() throws SQLException {
        // Create a form to add an employee
        JTextField firstNameField = new JTextField();
        JTextField fatherLastNameField = new JTextField();
        JTextField motherLastNameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField salaryField = new JTextField();

        Object[] fields = {
                "First Name:", firstNameField,
                "Last Name (Father):", fatherLastNameField,
                "Last Name (Mother):", motherLastNameField,
                "Email:", emailField,
                "Salary:", salaryField
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Add Employee", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            // Create a new Employee object with entered data
            Employee employee = new Employee(
                    0,
                    firstNameField.getText(),
                    fatherLastNameField.getText(),
                    motherLastNameField.getText(),
                    emailField.getText(),
                    Float.parseFloat(salaryField.getText())
            );

            // Save the new employee in the database
            employeeRepository.save(employee);

            // Refresh the employee table
            refreshEmployeeTable();

            JOptionPane.showMessageDialog(this, "Employee added successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void updateEmployee() {
        // Get the employee ID to update
        String employeeIdStr = JOptionPane.showInputDialog(this, "Enter the ID of the employee to update:", "Update Employee", JOptionPane.QUESTION_MESSAGE);
        if (employeeIdStr != null) {
            try {
                int employeeId = Integer.parseInt(employeeIdStr);

                // Fetch the employee from the database
                Employee employee = employeeRepository.findById(employeeId);

                if (employee != null) {
                    // Create a form pre-filled with employee data
                    JTextField firstNameField = new JTextField(employee.first_name());
                    JTextField fatherLastNameField = new JTextField(employee.pa_surname());
                    JTextField motherLastNameField = new JTextField(employee.ma_surname());
                    JTextField emailField = new JTextField(employee.email());
                    JTextField salaryField = new JTextField(String.valueOf(employee.salary()));

                    Object[] fields = {
                            "First Name:", firstNameField,
                            "Last Name (Father):", fatherLastNameField,
                            "Last Name (Mother):", motherLastNameField,
                            "Email:", emailField,
                            "Salary:", salaryField
                    };

                    int confirmResult = JOptionPane.showConfirmDialog(this, fields, "Update Employee", JOptionPane.OK_CANCEL_OPTION);
                    if (confirmResult == JOptionPane.OK_OPTION) {
                        Employee updatedEmployee = new Employee(
                                employee.id(),
                                firstNameField.getText(),
                                fatherLastNameField.getText(),
                                motherLastNameField.getText(),
                                emailField.getText(),
                                Float.parseFloat(salaryField.getText())
                        );

                        // Save changes in the database
                        employeeRepository.save(updatedEmployee);

                        // Refresh the employee table
                        refreshEmployeeTable();
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "No employee found with the specified ID", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Please enter a valid numeric ID", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error fetching employee data from the database", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void deleteEmployee() {
        // Get the employee ID to delete
        String employeeIdStr = JOptionPane.showInputDialog(this, "Enter the ID of the employee to delete:", "Delete Employee", JOptionPane.QUESTION_MESSAGE);
        if (employeeIdStr != null) {
            try {
                int employeeId = Integer.parseInt(employeeIdStr);

                // Confirm deletion
                int confirmResult = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this employee?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
                if (confirmResult == JOptionPane.YES_OPTION) {
                    // Delete the employee from the database
                    employeeRepository.delete(employeeId);

                    // Refresh the employee table
                    refreshEmployeeTable();
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Please enter a valid numeric employee ID", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
