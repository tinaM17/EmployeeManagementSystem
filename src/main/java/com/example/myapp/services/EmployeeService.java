package com.example.myapp.services;

import com.example.myapp.entities.Employee;
import java.util.List;

public interface EmployeeService {
    List<Employee> getAllEmployees();
    Employee getEmployeeById(int id);
    void addEmployee(Employee employee);
    void deleteEmployee(int id);
    void promoteToManager(int empId);

}
