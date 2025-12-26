package com.example.myapp.pages;

import com.example.myapp.entities.Employee;
import com.example.myapp.services.EmployeeService;
import com.example.myapp.services.SecurityService;

import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.apache.tapestry5.alerts.AlertManager;

public class EmployeeDetails {

    @Inject
    private EmployeeService employeeService;

    @Inject
    private SecurityService securityService;

    @Inject
    private AlertManager alertManager;

    @Property
    private Employee employee;

    private int empId;

    void onActivate(int id) {
        this.empId = id;
        this.employee = employeeService.getEmployeeById(id);
    }

    int onPassivate() { return empId; }

    /** Only ADMIN can see or run promote logic */
    public boolean getIsAdmin() {
        return securityService.getLoggedUser().getRole().getName().equals("ADMIN");
    }

    /** EVENT-LINK: bubble up promote event */
    Object onPromote(int id) {
        employeeService.promoteToManager(id);
        alertManager.success("Employee promoted to Manager!");
        return this;
    }

    /** ✔ ActionLink for IMAGE modal (Bootstrap handles the popup) */
    void onActionFromShowimage() {
        // No server-side action needed; modal is client-side
    }

    /** ✔ Close → redirect to EmployeeList */
//    Object onClose() {
//        return employeeList;
//    }

    public String getImagePathSafe() {
        if (employee.getImagePath() == null || employee.getImagePath().isBlank()) {
            return "/images/default-user.png";
        }
        return employee.getImagePath();
    }

}
