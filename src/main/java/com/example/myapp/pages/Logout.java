package com.example.myapp.pages;

import com.example.myapp.session.LoginSession;
import org.apache.tapestry5.annotations.InjectPage;
import org.apache.tapestry5.annotations.SessionState;

public class Logout {

    @SessionState
    private LoginSession loginSession;

    @InjectPage
    private Login loginPage;

    Object onActivate() {

        if (loginSession != null) {
            loginSession.setEmployee(null); // remove employee object
        }

        return loginPage; // redirect to login
    }
}
