package com.festpass.model;
import com.festpass.enums.Role;
public abstract class User{
    private static  int nextId=1;
    private int id;
    private String name;
    private String email;
    private String passwordHash;
    private Role role;
    public User(String name,String email,String passwordHash,Role role){
        this.id=nextId;
        nextId++;
        this.name=name;
        this.email=email;
        this.passwordHash=passwordHash;
        this.role=role;  
}       public int getId(){
            return id;
        }
        public String getName(){
            return name;
        }
        public String getEmail(){
            return email;
        }
        public String getPasswordHash(){
            return passwordHash;
        }
        public Role getRole(){
            return role;
        }
        public void setName(String name){
            this.name=name;
        }
        public void setemail(String email){
            this.email=email;
        }
        public abstract String dashboardTitle();
        @Override
        public String toString(){
            return "Name:"+name+  "  email:"+email+ " ID:"+id +"  Role:"+role;
        }
        
}  
