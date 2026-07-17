package com.college.sms;

import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.*;

/**
 * Simple admin login screen. Credentials are intentionally hard-coded
 * for demo purposes (harsh / hars) — this is fine for a college
 * mini project since the goal is to demonstrate Swing GUI + validation.
 */
public class LoginForm extends JFrame {

    private static final String VALID_USERNAME = "harsh";
    private static final String VALID_PASSWORD = "harsh";

    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginForm() {
        setTitle("College Management System - Login");
        setSize(420, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(235, 245, 251));

        JLabel title = new JLabel("Student Management System", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setBounds(30, 20, 360, 30);
        panel.add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 100, 100, 25);
        panel.add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(160, 100, 200, 25);
        panel.add(usernameField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 140, 100, 25);
        panel.add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(160, 140, 200, 25);
        panel.add(passwordField);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(160, 190, 100, 30);
        loginButton.setBackground(new Color(41, 128, 185));
        loginButton.setForeground(Color.WHITE);
        panel.add(loginButton);

        JLabel statusLabel = new JLabel("", SwingConstants.CENTER);
        statusLabel.setForeground(Color.RED);
        statusLabel.setBounds(30, 230, 360, 20);
        panel.add(statusLabel);

        loginButton.addActionListener((ActionEvent e) -> attemptLogin(statusLabel));
        passwordField.addActionListener((ActionEvent e) -> attemptLogin(statusLabel));

        add(panel);
    }

    private void attemptLogin(JLabel statusLabel) {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.equals(VALID_USERNAME) && password.equals(VALID_PASSWORD)) {
            statusLabel.setText("");
            new DashboardFrame(username).setVisible(true);
            this.dispose();
        } else {
            statusLabel.setText("Invalid username or password.");
        }
    }
}
