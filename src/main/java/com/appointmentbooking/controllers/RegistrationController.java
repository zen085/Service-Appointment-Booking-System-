
package com.appointmentbooking.controllers;

import java.sql.SQLException;

import javax.swing.JOptionPane;

import com.appointmentbooking.models.User;
import com.appointmentbooking.services.AuthenticationService;
import com.appointmentbooking.views.RegistrationFrame;

public class RegistrationController {

    private  final  RegistrationFrame registrationFrame;
    private  final  AuthenticationService authenticationService;

    public RegistrationController(
        RegistrationFrame registrationFrame,
        AuthenticationService authenticationService
    ){

        this.registrationFrame = registrationFrame;
        this.authenticationService = authenticationService;

        this.registrationFrame.setRegisterAction(
            e -> handleRegistration()
        );
    }

    private void handleRegistration(){

        String fullName = registrationFrame.getFullName();
        String email = registrationFrame.getEmail();
        String phone = registrationFrame.getPhone();
        String password = registrationFrame.getPassword();
        String confirmPassword = registrationFrame.getConfirmPassword();

        if(
            fullName.isBlank() || email.isBlank()||
            password.isBlank() || confirmPassword.isBlank()
        ){

            registrationFrame.setMessage(
            "Please fill in all required fields.",
            true
            );

            return;

        }

        if(!password.equals(confirmPassword)){
            
            registrationFrame.setMessage(
                "Passwords do not match.",
                true
            );
            registrationFrame.clearPasswords();

            return;            
        }
        registrationFrame.setRegisterButtonEnabled(false);

        try {
            
            User user = authenticationService.registerCustomer(
                fullName,
                email,
                password,
                phone
            );
            registrationFrame.setMessage(
                "Account created successfully.",
                false
            );
            registrationFrame.clearPasswords();

            JOptionPane.showMessageDialog(registrationFrame,
                "Welcome," + user.getFullname() +
                "! Your account has been created. "
                );
            registrationFrame.dispose();

            
        }catch (IllegalArgumentException e) {

            registrationFrame.setMessage(
                e.getMessage(),
                true
            );

            registrationFrame.clearPasswords();

        }catch (SQLException e) {

            registrationFrame.setMessage(
                "Registration failed. Please try again.",
                true
            );

            e.printStackTrace();

        }finally {

            registrationFrame.setRegisterButtonEnabled(true);
        }

    }
}