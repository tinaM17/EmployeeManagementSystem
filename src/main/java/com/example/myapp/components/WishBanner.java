package com.example.myapp.components;

import org.apache.tapestry5.annotations.Parameter;

public class WishBanner {

    @Parameter(required = true)
    private String employeeName;

    @Parameter(required = true)
    private String gender;

    public String getEmployeeName() {
        return employeeName;
    }

    public String getGender() {
        return gender;
    }

    public String getBannerColor() {
        return (gender != null && gender.equalsIgnoreCase("F"))
                ? "#ffb6c1"   // pink
                : "#87cefa";  // blue
    }
}
