package ui;

import dao.ComplaintDAO;
import dao.UserDAO;

import javax.swing.*;
import java.awt.*;

public class MessComplaintFrame extends JFrame {

    private String username;
    private JTextField titleField;
    private JTextArea descriptionArea;
    private JButton submitButton;

    public MessComplaintFrame(String username) {
        this.username = username;

        setTitle("Mess Admin Complaint");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel("Register Complaint to Warden", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        add(heading, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(4, 1, 10, 10));

        titleField = new JTextField();
        descriptionArea = new JTextArea(5, 20);

        formPanel.add(new JLabel("Complaint Title:"));
        formPanel.add(titleField);
        formPanel.add(new JLabel("Complaint Description:"));
        formPanel.add(new JScrollPane(descriptionArea));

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

        UserDAO userDAO = new UserDAO();
        int messAdminUserId = userDAO.getUserIdByUsername(username);

        if (messAdminUserId == -1) {
            JOptionPane.showMessageDialog(this, "Mess admin user not found");
            return;
        }

        ComplaintDAO complaintDAO = new ComplaintDAO();
        boolean success = complaintDAO.addMessAdminComplaint(messAdminUserId, title, description);

        if (success) {
            JOptionPane.showMessageDialog(this, "Complaint submitted successfully");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to submit complaint");
        }
    }
}