package com.college.sms;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 * Main application window shown after a successful login.
 * Displays all students in a table and provides buttons for
 * Add, Edit, Delete, Search, Refresh, and Logout.
 */
public class DashboardFrame extends JFrame {

    private final StudentDAO dao = new StudentDAO();
    private final String currentUserName;
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField searchField;
    private JLabel countLabel;

    private static final String[] COLUMNS = {"ID", "Name", "Course", "Year", "Email", "Phone"};

    public DashboardFrame(String username) {
        this.currentUserName = (username == null || username.isBlank()) ? "Admin" : username;
        setTitle("College Management System - Dashboard");
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ---- Top panel: title + search ----
        JPanel topPanel = new JPanel(new BorderLayout());
        JPanel headingPanel = new JPanel();
        headingPanel.setLayout(new BoxLayout(headingPanel, BoxLayout.Y_AXIS));
        JLabel heading = new JLabel("Student Records");
        heading.setFont(new Font("SansSerif", Font.BOLD, 22));
        heading.setForeground(new Color(0, 51, 102));
        JLabel userLabel = new JLabel("Signed in as: " + currentUserName);
        userLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        userLabel.setForeground(new Color(60, 60, 60));
        headingPanel.add(heading);
        headingPanel.add(userLabel);
        topPanel.add(headingPanel, BorderLayout.WEST);

        JPanel searchPanel = new JPanel();
        searchField = new JTextField(18);
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 12));
        JButton searchButton = new JButton("Search");
        searchButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        JButton refreshButton = new JButton("Show All");
        refreshButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        JLabel searchLabel = new JLabel("Search (ID/Name/Course):");
        searchLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(refreshButton);
        topPanel.add(searchPanel, BorderLayout.EAST);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // ---- Center: table ----
        tableModel = new DefaultTableModel(COLUMNS, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // read-only table; edits happen through the dialog
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(24);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // ---- Bottom: action buttons ----
        JPanel bottomPanel = new JPanel(new BorderLayout());
        JPanel buttonPanel = new JPanel();

        JButton addButton = new JButton("Add Student");
        JButton editButton = new JButton("Edit Selected");
        JButton deleteButton = new JButton("Delete Selected");
        JButton logoutButton = new JButton("Logout");

        addButton.setBackground(new Color(39, 174, 96));
        addButton.setForeground(Color.WHITE);
        editButton.setBackground(new Color(41, 128, 185));
        editButton.setForeground(Color.WHITE);
        deleteButton.setBackground(new Color(192, 57, 43));
        deleteButton.setForeground(Color.WHITE);

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(logoutButton);

        countLabel = new JLabel("Total Students: 0");
        countLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        countLabel.setForeground(new Color(0, 102, 204));
        countLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 0));

        bottomPanel.add(countLabel, BorderLayout.WEST);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // ---- Wire up actions ----
        addButton.addActionListener(e -> onAdd());
        editButton.addActionListener(e -> onEdit());
        deleteButton.addActionListener(e -> onDelete());
        searchButton.addActionListener(e -> onSearch());
        refreshButton.addActionListener(e -> refreshTable(dao.loadAll()));
        logoutButton.addActionListener(e -> onLogout());
        searchField.addActionListener(e -> onSearch());

        refreshTable(dao.loadAll());
    }

    private void refreshTable(List<Student> students) {
        tableModel.setRowCount(0);
        for (Student s : students) {
            tableModel.addRow(new Object[]{
                    s.getId(), s.getName(), s.getCourse(), s.getYear(), s.getEmail(), s.getPhone()
            });
        }
        countLabel.setText("Total Students: " + students.size());
    }

    private void onAdd() {
        StudentDialog dialog = new StudentDialog(this, "Add Student", null);
        dialog.setVisible(true);
        if (dialog.isSaved()) {
            Student s = dialog.getResult();
            if (dao.idExists(s.getId())) {
                JOptionPane.showMessageDialog(this,
                        "A student with ID '" + s.getId() + "' already exists.",
                        "Duplicate ID", JOptionPane.ERROR_MESSAGE);
                return;
            }
            dao.addStudent(s);
            refreshTable(dao.loadAll());
            JOptionPane.showMessageDialog(this, "Student added successfully.");
        }
    }

    private void onEdit() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student to edit.",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String id = (String) tableModel.getValueAt(row, 0);
        Student existing = findById(id);
        if (existing == null) return;

        StudentDialog dialog = new StudentDialog(this, "Edit Student", existing);
        dialog.setVisible(true);
        if (dialog.isSaved()) {
            dao.updateStudent(dialog.getResult());
            refreshTable(dao.loadAll());
            JOptionPane.showMessageDialog(this, "Student updated successfully.");
        }
    }

    private void onDelete() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student to delete.",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String id = (String) tableModel.getValueAt(row, 0);
        String name = (String) tableModel.getValueAt(row, 1);

        int confirm = JOptionPane.showConfirmDialog(this,
                "Delete student '" + name + "' (ID: " + id + ")?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            dao.deleteStudent(id);
            refreshTable(dao.loadAll());
        }
    }

    private void onSearch() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            refreshTable(dao.loadAll());
            return;
        }
        refreshTable(dao.search(keyword));
    }

    private void onLogout() {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?",
                "Confirm Logout", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            new LoginForm().setVisible(true);
            this.dispose();
        }
    }

    private Student findById(String id) {
        for (Student s : dao.loadAll()) {
            if (s.getId().equalsIgnoreCase(id)) return s;
        }
        return null;
    }
}
