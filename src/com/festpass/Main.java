package com.festpass;

import com.festpass.model.User;
import com.festpass.model.Student;
import com.festpass.model.Coordinator;
import com.festpass.model.Admin;

public class Main {

    public static void main(String[] args) {

        User[] users = {
            new Student("Asha", "asha@college.edu", "pw123", "21CS01", "CSE", 2),
            new Coordinator("Ravi", "ravi@college.edu", "pw456"),
            new Admin("Meena", "meena@college.edu", "pw789")
        };

        for (User u : users) {
            System.out.println(u);
            System.out.println(u.dashboardTitle());
            System.out.println("-----");
        }
    }
}
