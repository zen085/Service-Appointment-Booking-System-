package com.appointmentbooking.security;

import  org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil{

    // hash passwords
    public static  String hashPassword(String password){

        if(password == null || password.isBlank()){
            throw  new IllegalArgumentException("Password can not be empty.");
            
        }

        return  BCrypt.hashpw(password, BCrypt.gensalt(12));
    }

    // verify a passwords against its stored hash
    public static boolean  checkPassword(String password,String hashedPassword){
        
        if(password == null || hashedPassword == null){
            return  false;
        }
        try {
            return  BCrypt.checkpw(password, hashedPassword);
        } catch (IllegalArgumentException e) {
            return  false;
        }
    }
}
