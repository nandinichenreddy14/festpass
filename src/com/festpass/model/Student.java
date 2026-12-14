package com.festpass.model;

import com.festpass.enums.Role;

public class Student extends User {
    private String rollNo;
    private String branch;
    private int year;

    public Student(String name, String email, String passwordHash, String rollNo, String branch, int year) {
        super(name, email, passwordHash, Role.STUDENT);
        this.rollNo = rollNo;
        this.branch = branch;
        this.year = year;
    }

    @Override
    public String dashboardTitle() {
        return "Student menu";
    }
}
