package com.nikita.EmployeeJDBC.DAO;

import java.util.List;

import com.nikita.EmployeeJDBC.Entity.EmployeeEntity;

public interface EmployeeDAO {
	// Insert new employee
    void insertEmployee(EmployeeEntity employee);

    // Update existing employee
    void updateEmployee(EmployeeEntity employee);

    // Delete employee by ID
    void deleteEmployee(int id);

    // Get employee by ID
    EmployeeEntity getEmployeeById(int id);

    // Get all employees
    List<EmployeeEntity> getAllEmployees();
}
