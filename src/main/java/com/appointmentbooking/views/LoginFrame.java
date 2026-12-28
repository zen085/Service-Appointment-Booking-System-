package com.appointmentbooking.views;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;


public class LoginFrame extends JFrame {

    private final JTextField emailField;
    private final JPasswordField passwordField;
    private final JButton loginButton;
    private final JLabel messageLabel;
    private final JButton registerButton;

    public LoginFrame(){

        setTitle("Appointment Booking - Login");
        setSize(400,350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // main panel
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20,30,20,30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,5,8,5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // heading
        JLabel titleLabel = new JLabel("Welcome Back");
        titleLabel.setFont(new Font("Arial",Font.BOLD,24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc. gridwidth = 2;
        panel.add(titleLabel,gbc);

        // email Label
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        
        panel.add(new JLabel("Email:"),gbc);

        // Email field
        emailField = new JTextField(20);

        gbc.gridx = 1;
        panel.add(emailField,gbc);

        // password Label
        gbc.gridx = 0;
        gbc.gridy = 2;

        panel.add(new JLabel("Password:"),gbc);

        // Password field
        passwordField =  new JPasswordField(20);

        gbc.gridx = 1;
        panel.add(passwordField,gbc);

        // message Label
        messageLabel = new JLabel("");

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;

        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(messageLabel,gbc);

        // Login button
        loginButton = new JButton("Login");

        gbc.gridy = 4;
        panel.add(loginButton,gbc);

        // Register button
        registerButton = new JButton("Create Account");

        gbc.gridy = 5;
        panel.add(registerButton, gbc);

        add(panel);
    }

    // get email entered
    public String getEmail(){
        return  emailField.getText().trim();
    }

    // get password entered
    public String getPassword(){
        return  new String(passwordField.getPassword());
    }

    // clear password field
    public void clearPassword(){
        passwordField.setText("");
    }

    // allow controller to handles login button click
    public void setLoginAction(ActionListener listener){
        loginButton.addActionListener(listener);
    }

    // allow controller to handles register button click
    public void setRegisterAction(ActionListener listener) {
        registerButton.addActionListener(listener);
    }

    // display message to the user
    public void setMessage(String message, boolean isError){
        messageLabel.setText(message);

        if(isError){
            messageLabel.setForeground(Color.RED);

        }else{
            messageLabel.setForeground(Color.green);
        }
    }

    // enable or disable login button
    public void setLoginButtonEnabled(boolean enabled){
        loginButton.setEnabled(enabled);
    }

    

}
