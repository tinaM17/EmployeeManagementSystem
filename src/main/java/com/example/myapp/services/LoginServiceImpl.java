package com.example.myapp.services;

import com.example.myapp.dao.EmployeeDao;
import com.example.myapp.entities.Employee;
import com.example.myapp.session.LoginSession;
import org.apache.tapestry5.annotations.SessionState;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.springframework.stereotype.Service;

public class LoginServiceImpl implements LoginService {

    @Inject
    private EmployeeDao employeeDao;

   @Inject
    private LoginSession loginSession;

    @Override
    public Employee login(String username, String password) {

        Employee emp = employeeDao.findByName(username);

        if (emp != null) {
            loginSession.setEmployee(emp);  // NOW works!
            return emp;
        }

        return null;
    }

    @Override
    public Employee getLoggedInUser() {
        return loginSession.getEmployee();
    }
}
