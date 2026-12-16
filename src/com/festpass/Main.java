package com.festpass;

import com.festpass.model.Event;
import com.festpass.model.Pass;

import java.time.LocalDateTime;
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
        Event e = new Event("Hackathon", LocalDateTime.of(2027, 1, 20, 10, 30), 2);
        System.out.println(e.bookSeat());
        System.out.println(e.bookSeat());
        System.out.println(e.bookSeat());
        System.out.println(e);
        Pass p = new Pass("FEST-001", 1, LocalDateTime.now());
        System.out.println(p.code());
        System.out.println(p);
        LocalDateTime t = LocalDateTime.of(2027, 1, 20, 9, 0);
Pass a = new Pass("FEST-002", 5, t);
Pass b = new Pass("FEST-002", 5, t);
System.out.println(a == b);
System.out.println(a.equals(b));
    }
}
