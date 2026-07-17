package com.college.sms;

import javax.swing.*;

/**
 * Entry point for the College Management System.
 * Launches the login screen on the Swing event dispatch thread.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // fall back to default look and feel if system L&F is unavailable
            }
            new LoginForm().setVisible(true);
        });
    }
}
