package com.festpass.model;
import com.festpass.enums.Role;
public class User{
    private int id;
    private String name;
    private String email;
    private String passwordHash;
    private Role role;
    public User(String name,String email,String passwordHash,Role role){
        this.name=name;
        this.email=email;
        this.passwordHash=passwordHash;
        this.role=role;
}
}
