package ui;

import dao.ComplaintDAO;
import dao.StudentDAO;

import javax.swing.*;
import java.awt.*;

public class StudentComplaintFrame extends JFrame {

    private String username;
    private JTextField titleField;
    private JTextArea descriptionArea;
    private JButton submitButton;

    public StudentComplaintFrame(String username) {
        this.username = username;

        setTitle("Register Complaint");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel("Register Complaint", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        add(heading, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(4, 1, 10, 10));

        titleField = new JTextField();
        descriptionArea = new JTextArea(5, 20);
        JScrollPane scrollPane = new JScrollPane(descriptionArea);

        formPanel.add(new JLabel("Complaint Title:"));
        formPanel.add(titleField);
        formPanel.add(new JLabel("Complaint Description:"));
        formPanel.add(scrollPane);

        add(formPanel, BorderLayout.CENTER);

        submitButton = new JButton("Submit Complaint");
        submitButton.addActionListener(e -> submitComplaint());
        add(submitButton, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void submitComplaint() {
        String title = titleField.getText().trim();
        String description = descriptionArea.getText().trim();

        if (title.isEmpty() || description.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields");
            return;
        }

        StudentDAO studentDAO = new StudentDAO();
        int studentId = studentDAO.getStudentIdByUsername(username);

        if (studentId == -1) {
            JOptionPane.showMessageDialog(this, "Student not found");
            return;
        }

        ComplaintDAO complaintDAO = new ComplaintDAO();
        boolean success = complaintDAO.addStudentComplaint(studentId, title, description);

        if (success) {
            JOptionPane.showMessageDialog(this, "Complaint submitted successfully");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to submit complaint");
        }
    }
}