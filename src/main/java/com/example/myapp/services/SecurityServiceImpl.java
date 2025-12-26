package com.example.myapp.services;

import com.example.myapp.entities.Employee;
import com.example.myapp.session.LoginSession;

import org.apache.tapestry5.annotations.SessionState;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

public class SecurityServiceImpl implements SecurityService {

    @Inject
    private LoginSession loginSession;

    @Override
    public Employee getLoggedUser() {
        return loginSession.getEmployee();
    }

    @Override
    public boolean hasPermission(String permissionName) {

        Employee emp = getLoggedUser();

        if (emp == null) return false;

        // If no role → deny
        if (emp.getRole() == null) return false;

        // ADMIN always allowed
        if ("ADMIN".equalsIgnoreCase(emp.getRole().getName())) {
            return true;
        }

        // No permission list → deny
        if (emp.getPermissions() == null || emp.getPermissions().isEmpty())
            return false;

        // Check permission list
        return emp.getPermissions()
                .stream()
                .anyMatch(p -> p.getName().equalsIgnoreCase(permissionName));
    }
}