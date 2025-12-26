package com.example.myapp.pages;

import com.example.myapp.entities.Employee;
import com.example.myapp.services.EmployeeService;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.annotations.InjectPage;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.apache.tapestry5.upload.services.UploadedFile;

import jakarta.servlet.ServletContext;
import java.io.File;
import java.time.LocalDate;

public class AddEditEmployee {

    @Property
    private Integer employeeId;

    @Property
    private String name;

    @Property
    private Integer age;

    @Property
    private String address;

    @Property
    private String gender;     // <-- SIMPLE TEXT FIELD (M/F)

    @Property
    private LocalDate dob;     // <-- WORKS WITH <input type="date">

    @Property
    private UploadedFile uploadedImage;

    @Inject
    private EmployeeService employeeService;

    @InjectPage
    private EmployeeList employeeList;

    @Inject
    private ServletContext servletContext;

    private String uploadDir;

    void setupRender() {
        uploadDir = servletContext.getRealPath("/uploads");

        File folder = new File(uploadDir);
        if (!folder.exists()) {
            folder.mkdirs();
        }
    }

    void onActivate(Integer id) {
        if (id != null) {
            employeeId = id;
            Employee emp = employeeService.getEmployeeById(id);

            if (emp != null) {
                name = emp.getName();
                age = emp.getAge();
                address = emp.getAddress();
                gender = emp.getGender();
                dob = emp.getDob();
            }
        }
    }

    Integer onPassivate() {
        return employeeId;
    }

    Object onSuccess() {

        Employee emp = (employeeId == null)
                ? new Employee()
                : employeeService.getEmployeeById(employeeId);

        emp.setName(name);
        emp.setAge(age);
        emp.setAddress(address);
        emp.setGender(gender);   // <-- SAVE GENDER
        emp.setDob(dob);         // <-- SAVE DOB

        // IMAGE UPLOAD
        if (uploadedImage != null) {

            String fileName = System.currentTimeMillis() + "_" + uploadedImage.getFileName();

            File destination = new File(uploadDir, fileName);
            uploadedImage.write(destination);

            emp.setImagePath("/uploads/" + fileName);
        }

        employeeService.addEmployee(emp);

        return employeeList;
    }

    public String getPageTitle() {
        return (employeeId == null) ? "Add Employee" : "Edit Employee";
    }
}
