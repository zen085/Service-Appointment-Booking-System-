package com.appointmentbooking.models;

import java.time.LocalDateTime;

public class User {

    private  int userId;
    private String fullname;
    private String email;
    private String passwordHash;
    private String phone;
    private String role;
    private String businessName;
    private LocalDateTime createdAt;

    public User(){

    }

    public User(
        int userId,String fullname,String email,
        String passwordHash,String phone,String role,
        String businessName,LocalDateTime createdAt
    ){
        this.userId = userId;
        this.fullname = fullname;
        this.email = email;
        this.passwordHash = passwordHash;
        this.phone = phone;
        this.role = role;
        this.businessName = businessName;
        this.createdAt = createdAt;

    }
    public int getUserId(){
        return  userId;
    }

    public void setUserId(int userId){
        this.userId = userId;

    }

    public String getFullname(){
        return  fullname;

    }

    public void setFullname(String fullname){
        this.fullname = fullname;
    }

    public String getEmail() {
            return email;
        }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRole(){
        return  role;
    }

    public void setRole(String role){
        this.role = role;
    }

    public String getBusinessName(){
        return  businessName;
    }

    public void setBusinessName(String businessName){
        this.businessName = businessName;
    }

    public LocalDateTime getCreatedAt(){
        return  createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt = createdAt;
    }
    
}
