package com.example.myapp.services;

import com.example.myapp.entities.Employee;

public interface LoginService {
    Employee login(String username, String password);
    Employee getLoggedInUser();
}


