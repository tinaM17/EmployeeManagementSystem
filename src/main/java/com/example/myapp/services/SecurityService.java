package com.example.myapp.services;

import com.example.myapp.entities.Employee;

public interface SecurityService {

    Employee getLoggedUser();

    boolean hasPermission(String permissionName);
}
