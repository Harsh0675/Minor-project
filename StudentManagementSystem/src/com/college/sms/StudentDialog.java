package com.college.sms;

import javax.swing.*;
import java.awt.*;

/**
 * Modal dialog used for both "Add Student" and "Edit Student".
 * If an existing Student is passed in, its fields pre-fill the form
 * and the ID field is locked (IDs should not change once created).
 */
public class StudentDialog extends JDialog {

    private JTextField idField, nameField, courseField, yearField, emailField, phoneField;
    private boolean saved = false;
    private Student result;

    public StudentDialog(JFrame parent, String title, Student existing) {
        super(parent, title, true);
        setSize(380, 350);
        setLocationRelativeTo(parent);
        setLayout(new GridLayout(0, 2, 8, 8));
        setResizable(false);

        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        add(new JLabel("Student ID:"));
        idField = new JTextField();
        add(idField);

        add(new JLabel("Full Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Course:"));
        courseField = new JTextField();
        add(courseField);

        add(new JLabel("Year (1-4):"));
        yearField = new JTextField();
        add(yearField);

        add(new JLabel("Email:"));
        emailField = new JTextField();
        add(emailField);

        add(new JLabel("Phone:"));
        phoneField = new JTextField();
        add(phoneField);

        JButton saveButton = new JButton("Save");
        saveButton.setBackground(new Color(39, 174, 96));
        saveButton.setForeground(Color.WHITE);
        JButton cancelButton = new JButton("Cancel");

        add(saveButton);
        add(cancelButton);

        if (existing != null) {
            idField.setText(existing.getId());
            idField.setEditable(false); // don't allow ID changes on edit
            nameField.setText(existing.getName());
            courseField.setText(existing.getCourse());
            yearField.setText(String.valueOf(existing.getYear()));
            emailField.setText(existing.getEmail());
            phoneField.setText(existing.getPhone());
        }

        saveButton.addActionListener(e -> onSave());
        cancelButton.addActionListener(e -> dispose());
    }

    private void onSave() {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String course = courseField.getText().trim();
        String yearText = yearField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();

        if (id.isEmpty() || name.isEmpty() || course.isEmpty() || yearText.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "ID, Name, Course, and Year are required fields.",
                    "Missing Information", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int year;
        try {
            year = Integer.parseInt(yearText);
            if (year < 1 || year > 4) {
                JOptionPane.showMessageDialog(this, "Year must be between 1 and 4.",
                        "Invalid Year", JOptionPane.WARNING_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Year must be a number.",
                    "Invalid Year", JOptionPane.WARNING_MESSAGE);
            return;
        }

        result = new Student(id, name, course, year, email, phone);
        saved = true;
        dispose();
    }

    public boolean isSaved() {
        return saved;
    }

    public Student getResult() {
        return result;
    }
}
