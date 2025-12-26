package com.example.myapp.session;

import com.example.myapp.entities.Employee;
import java.io.Serializable;

public class LoginSession implements Serializable {

    private Employee employee;

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee emp) {
        this.employee = emp;
    }

    public boolean isLoggedIn() {
        return employee != null;
    }

    public void logout() {
        employee = null;
    }
}