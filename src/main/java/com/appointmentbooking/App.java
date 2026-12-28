package com.appointmentbooking;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import com.appointmentbooking.controllers.LoginController;
import com.appointmentbooking.controllers.RegistrationController;
import com.appointmentbooking.models.User;
import com.appointmentbooking.services.AuthenticationService;
import com.appointmentbooking.views.LoginFrame;
import com.appointmentbooking.views.RegistrationFrame;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginFrame loginFrame = new LoginFrame();

            loginFrame.setRegisterAction(e ->{
                RegistrationFrame registrationFrame = new RegistrationFrame();
                AuthenticationService authenticationService = new AuthenticationService();

                new RegistrationController(
                    registrationFrame,
                    authenticationService
                );
                registrationFrame.setVisible(true);


            });

            AuthenticationService authenticationService = new AuthenticationService();

            new LoginController(
                loginFrame,
                authenticationService,
                user -> handleLoginSuccess(user,loginFrame)
            );

            loginFrame.setVisible(true);
        });

    }
    
    private static void handleLoginSuccess(
        User user,
        LoginFrame loginFrame
    ){
        loginFrame.dispose();

        if("ADMIN".equals(user.getRole())){
            JOptionPane.showMessageDialog(null,
                "Welcome, " + user.getFullname() + " (Admin)"
            );

            // admin dashboard will be opened here
        }else if("CUSTOMER".equals(user.getRole())){

        JOptionPane.showMessageDialog(
                            null,
                            "Welcome, " + user.getFullname() + " (Customer)"
                    );

                    // Customer dashboard will be opened here.
            }

    }
}
