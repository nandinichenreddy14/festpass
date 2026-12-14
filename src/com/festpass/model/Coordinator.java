package com.festpass.model;
import com.festpass.enums.Role;
public class Coordinator extends User {
    public Coordinator(String name,String email,String passwordHash){
        super(name, email, passwordHash, Role.COORDINATOR);
    }
    @Override
    public String dashboardTitle(){
        return "coordinator menu";
    }
}
