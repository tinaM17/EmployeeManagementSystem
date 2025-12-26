package com.example.myapp.pages;

import com.example.myapp.entities.Employee;
import com.example.myapp.services.EmployeeService;
import com.example.myapp.services.SecurityService;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.ioc.annotations.Inject;

import java.util.List;

public class EmployeeList {

    @Inject
    private EmployeeService employeeService;

    @Inject
    private SecurityService securityService;

    @Property
    private Employee employee;


    public boolean getCanEdit() {
        return securityService.hasPermission("EDIT_EMPLOYEE");
    }

    public boolean getCanDelete() {
        return securityService.hasPermission("DELETE_EMPLOYEE");
    }

    public List<Employee> getEmployees() {
        return employeeService.getAllEmployees();
    }

    Object onDelete(int id) {
        if (getCanDelete()) {
            employeeService.deleteEmployee(id);
        }
        return this;
    }
}
