package ui;

import dao.MessTicketDAO;
import dao.StudentDAO;

import javax.swing.*;
import java.awt.*;

public class MessTicketFrame extends JFrame {

    private String username;
    private JComboBox<String> mealComboBox;
    private JButton generateButton;

    public MessTicketFrame(String username) {
        this.username = username;

        setTitle("Generate Mess Ticket");
        setSize(450, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("Select Meal:"));

        mealComboBox = new JComboBox<>(new String[]{"Breakfast", "Lunch", "Dinner"});
        add(mealComboBox);

        add(new JLabel(""));

        generateButton = new JButton("Generate Ticket");
        add(generateButton);

        generateButton.addActionListener(e -> generateMessTicket());

        setVisible(true);
    }

    private void generateMessTicket() {
        StudentDAO studentDAO = new StudentDAO();
        MessTicketDAO ticketDAO = new MessTicketDAO();

        int studentId = studentDAO.getStudentIdByUsername(username);

        if (studentId == -1) {
            JOptionPane.showMessageDialog(this, "Student not found");
            return;
        }

        if (!studentDAO.hasMarkedAttendanceToday(studentId)) {
            JOptionPane.showMessageDialog(this, "Mark attendance first to get mess ticket");
            return;
        }

        String mealType = (String) mealComboBox.getSelectedItem();

        if (ticketDAO.hasTicketForMeal(studentId, mealType)) {
            JOptionPane.showMessageDialog(this, "You already generated a ticket for " + mealType);
            return;
        }

        int tokenNumber = ticketDAO.getNextTokenNumber(mealType);
        boolean success = ticketDAO.generateTicket(studentId, mealType, tokenNumber);

        if (success) {
            JOptionPane.showMessageDialog(this,
                    "Mess ticket generated successfully\nMeal: " + mealType + "\nToken Number: " + tokenNumber);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to generate mess ticket");
        }
    }
}