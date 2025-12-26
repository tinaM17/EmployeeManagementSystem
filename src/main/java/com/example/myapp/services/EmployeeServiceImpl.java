package com.example.myapp.services;

import com.example.myapp.dao.EmployeeDao;
import com.example.myapp.entities.Employee;
import com.example.myapp.entities.Role;
import jakarta.inject.Inject;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


public class EmployeeServiceImpl implements EmployeeService {

    @Inject
    private EmployeeDao employeeDao;

    @Override
    public List<Employee> getAllEmployees() {
        return employeeDao.getAllEmployees();
    }

    @Override
    public Employee getEmployeeById(int id) {
        return employeeDao.getEmployeeById(id);
    }

    @Override
    public void addEmployee(Employee employee) {
        employeeDao.saveEmployee(employee);
    }

    @Override
    public void deleteEmployee(int id) {
        employeeDao.deleteEmployee(id);
    }

    @Override
    @Transactional
    public void promoteToManager(int empId) {
        Employee emp = employeeDao.getEmployeeById(empId);
        if (emp != null) {
            Role managerRole = employeeDao.getRoleByName("MANAGER");
            emp.setRole(managerRole);
            employeeDao.saveEmployee(emp);
        }
    }

}
