package com.example.myapp.pages;

import com.example.myapp.entities.Employee;
import com.example.myapp.services.LoginService;
import com.example.myapp.session.LoginSession;

import org.apache.tapestry5.annotations.InjectPage;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.annotations.Persist;
import org.apache.tapestry5.annotations.SessionState;
import org.apache.tapestry5.ioc.annotations.Inject;

public class Login {

    @Property
    private String username;

    @Property
    private String password; // currently unused (until password column added)

    @Persist
    @Property
    private String errorMessage;

    @Inject
    private LoginService loginService;

    @SessionState
    private LoginSession loginSession;

    @InjectPage
    private EmployeeList employeeList;

    /**
     * Validate form input.
     */
    void onValidateFromLoginForm() {

        Employee emp = loginService.login(username, password);

        if (emp == null) {
            errorMessage = "Invalid username!";
        } else {
            errorMessage = null;
            loginSession.setEmployee(emp);  // save logged-in user
        }
    }

    /**
     * Executed when validation succeeds.
     */
    Object onSuccess() {
        if (errorMessage == null) {
            return employeeList; // redirect to employee list
        }
        return null;
    }

    void onPrepareForRender() {
        // Reset message if refreshing page
        if (errorMessage != null && username == null) {
            errorMessage = null;
        }
    }
}
