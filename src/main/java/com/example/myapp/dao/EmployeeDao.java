package com.example.myapp.dao;

import com.example.myapp.entities.Employee;
import com.example.myapp.entities.Role;

import java.util.List;

public interface EmployeeDao {

    List<Employee> getAllEmployees();

    Employee getEmployeeById(int id);

    void saveEmployee(Employee employee);

    void deleteEmployee(int id);

    Employee findByName(String username);

    Role getRoleByName(String name);

}
