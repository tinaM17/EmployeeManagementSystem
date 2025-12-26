package com.example.myapp.components;

import com.example.myapp.entities.Employee;
import org.apache.tapestry5.annotations.Parameter;

import java.time.LocalDate;

public class EmpBday {

    @Parameter(required = true)
    private Employee employee;

    // 🔥 REQUIRED Getter so Tapestry can bind "employee"
    public Employee getEmployee() {
        return employee;
    }

    // Check if today is birthday
    public boolean getBirthday() {
        if (employee == null || employee.getDob() == null)
            return false;

        LocalDate today = LocalDate.now();
        LocalDate dob = employee.getDob();

        return today.getMonth() == dob.getMonth()
                && today.getDayOfMonth() == dob.getDayOfMonth();
    }
}
