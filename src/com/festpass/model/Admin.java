package com.festpass.model;

import com.festpass.enums.Role;

public class Admin extends User {
    @Override
    public String dashboardTitle() {
        return "Admin menu";
    }

    public Admin(String name,String email,String passwordHash){
        super(name,email,passwordHash,Role.ADMIN);
    }
}
