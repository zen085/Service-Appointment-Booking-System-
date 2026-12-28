package com.appointmentbooking.views;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

/**
 * RegistrationFrame
 */
public class RegistrationFrame extends JFrame {
    
    private final JTextField fullnameField;
    private final JTextField emailField;
    private final JTextField phoneField;
    private final JPasswordField passwordField;
    private final JPasswordField confirmPasswordField;
    private final JButton registerButton;
    private final JLabel messageLabel;

    // public RegistrationFrame(){
        
    //     setTitle("Appointment Booking - Registration");
    //     setSize(450,480);
    //     setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    //     setLocationRelativeTo(null);
    //     setResizable(false);

    //     JPanel panel = new JPanel(new GridBagLayout());
    //     panel.setBorder(
    //         BorderFactory.createEmptyBorder(20,30,20,30)
    //     );
    //     GridBagConstraints gbc = new GridBagConstraints();
    //     gbc.insets = new Insets(7,5,7,5);
    //     gbc.fill = GridBagConstraints.HORIZONTAL;
    //     gbc.weightx = 1.0;

    //     JLabel titleLabel = new JLabel("Create Account");
    //     titleLabel.setFont(new Font("Arial",Font.BOLD,24));
    //     titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

    //     gbc.gridx = 0;
    //     gbc.gridy = 0;
    //     gbc.gridwidth = 2;
    //     panel.add(titleLabel,gbc);

    //     // fullname
    //     gbc.gridx = 0;
    //     gbc.gridy = 1;
    //     panel.add(new JLabel("Full Name:"),gbc);

    //     fullnameField = new JTextField(20);
    //     gbc.gridx = 1;
    //     panel.add(fullnameField,gbc);

    //     // email
    //     gbc.gridx = 0;
    //     gbc.gridy = 2;
    //     panel.add(new JLabel("Email:"),gbc);

    //     emailField = new JTextField(20);
    //     gbc.gridx = 1;
    //     panel.add(emailField,gbc);

    //     // phone
    //     gbc.gridx = 0;
    //     gbc.gridy = 3;
    //     panel.add(new JLabel("Phone:"),gbc);

    //     phoneField = new JTextField(20);
    //     gbc.gridx = 1;
    //     panel.add(phoneField,gbc);

    //     // password
    //     gbc.gridx = 0;
    //     gbc.gridy = 4;
    //     panel.add(new JLabel("Password:"));

    //     passwordField = new JPasswordField(20);
    //     gbc.gridx = 1;
    //     panel.add(passwordField,gbc);

    //     // confirm password
    //     gbc.gridx = 0;
    //     gbc.gridy = 5;
    //     panel.add(new JLabel("Confirm Password:"),gbc);

    //     confirmPasswordField  = new JPasswordField(20);
    //     gbc.gridx = 1;
    //     panel.add(confirmPasswordField,gbc);

    //     // message
    //     messageLabel = new JLabel("");
    //     messageLabel.setHorizontalAlignment(SwingConstants.CENTER);

    //     gbc.gridx = 0;
    //     gbc.gridy = 6;
    //     gbc.gridwidth = 2;
    //     panel.add(messageLabel,gbc);

    //     // register button
        
    //     registerButton = new JButton("Register");

    //     gbc.gridy = 7;
    //     panel.add(registerButton,gbc);

    //     add(panel);
    // }

public RegistrationFrame() {

    setTitle("Appointment Booking - Registration");
    setSize(450, 480);
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    setLocationRelativeTo(null);
    setResizable(false);

    // Main panel
    JPanel mainPanel = new JPanel(new BorderLayout(15, 20));
    mainPanel.setBorder(
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
    );

    // Title
    JLabel titleLabel = new JLabel("Create Account");
    titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
    titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

    mainPanel.add(titleLabel, BorderLayout.NORTH);

    // Form panel
    JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 15));

    formPanel.add(new JLabel("Full Name:"));
    fullnameField = new JTextField(20);
    formPanel.add(fullnameField);

    formPanel.add(new JLabel("Email:"));
    emailField = new JTextField(20);
    formPanel.add(emailField);

    formPanel.add(new JLabel("Phone:"));
    phoneField = new JTextField(20);
    formPanel.add(phoneField);

    formPanel.add(new JLabel("Password:"));
    passwordField = new JPasswordField(20);
    formPanel.add(passwordField);

    formPanel.add(new JLabel("Confirm Password:"));
    confirmPasswordField = new JPasswordField(20);
    formPanel.add(confirmPasswordField);

    mainPanel.add(formPanel, BorderLayout.CENTER);

    // Bottom panel
    JPanel bottomPanel = new JPanel(new GridLayout(2, 1, 5, 10));

    messageLabel = new JLabel(" ");
    messageLabel.setHorizontalAlignment(SwingConstants.CENTER);

    registerButton = new JButton("Register");

    bottomPanel.add(messageLabel);
    bottomPanel.add(registerButton);

    mainPanel.add(bottomPanel, BorderLayout.SOUTH);

    add(mainPanel);
}



    public String getFullName() {
        return fullnameField.getText().trim();
    }

    public String getEmail() {
        return emailField.getText().trim();
    }

    public String getPhone() {
        return phoneField.getText().trim();
    }

    public String getPassword() {
        return new String(passwordField.getPassword());
    }

    public String getConfirmPassword() {
        return new String(confirmPasswordField.getPassword());
    }

    public void clearPasswords() {
        passwordField.setText("");
        confirmPasswordField.setText("");
    }

    public void setRegisterAction(ActionListener listener) {
        registerButton.addActionListener(listener);
    }

    public void setMessage(String message, boolean isError) {
        messageLabel.setText(message);

        if (isError) {
            messageLabel.setForeground(Color.RED);
        } else {
            messageLabel.setForeground(new Color(0, 128, 0));
        }
    }

    public void setRegisterButtonEnabled(boolean enabled) {
        registerButton.setEnabled(enabled);
    }

    
}