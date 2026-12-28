package com.appointmentbooking.controllers;

import java.sql.SQLException;
import java.util.Optional;
import java.util.function.Consumer;

import com.appointmentbooking.models.User;
import com.appointmentbooking.services.AuthenticationService;
import com.appointmentbooking.views.LoginFrame;


public class LoginController {
    
    private final LoginFrame loginFrame;
    private final AuthenticationService authenticationService;
    private final Consumer<User> onLoginSuccess;

    public LoginController(
        LoginFrame loginFrame,
        AuthenticationService authenticationService,
        Consumer<User> onLoginSuccess
    ){
        this.loginFrame = loginFrame;
        this.authenticationService = authenticationService;
        this.onLoginSuccess = onLoginSuccess;

        // listen for login  button clicks
        this.loginFrame.setLoginAction( e -> handleLogin());
    }

    private void handleLogin(){
        
        String email = loginFrame.getEmail();
        String password = loginFrame.getPassword();

        // basic input validation
        if(email.isBlank() || password.isBlank()){
            loginFrame.setMessage(
                "Please enter your email and password.",
                true
            );

            return;
        }

        loginFrame.setLoginButtonEnabled(false);
        loginFrame.setMessage("Authenticating....", false);

        try {
            
            Optional<User> result = authenticationService.login(email, password);
            
            if(result.isPresent()){
                User loggedInUser = result.get();
                loginFrame.clearPassword();

                 // notify login success
                 onLoginSuccess.accept(loggedInUser);
            }else{
                loginFrame.setMessage(
                    "Invalid email or password.",
                    true
                );
                loginFrame.clearPassword();

            }

           

        } catch (SQLException e) {
            loginFrame.setMessage(
                "Unable to connect to the database.",
                true
            );
            loginFrame.clearPassword();
            e.printStackTrace();
            
        }finally{
            loginFrame.setLoginButtonEnabled(true);
        }
    }
}
