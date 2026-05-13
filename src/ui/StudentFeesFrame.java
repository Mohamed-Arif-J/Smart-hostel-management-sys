package ui;

import dao.FeeDAO;
import dao.StudentDAO;
import model.Fee;

import javax.swing.*;
import java.awt.*;

public class StudentFeesFrame extends JFrame {

    private String username;

    public StudentFeesFrame(String username) {
        this.username = username;

        setTitle("View Fees");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(7, 2, 10, 10));

        loadFeeDetails();

        setVisible(true);
    }

    private void loadFeeDetails() {
        StudentDAO studentDAO = new StudentDAO();
        FeeDAO feeDAO = new FeeDAO();

        int studentId = studentDAO.getStudentIdByUsername(username);

        if (studentId == -1) {
            JOptionPane.showMessageDialog(this, "Student not found");
            dispose();
            return;
        }

        Fee fee = feeDAO.getFeeByStudentId(studentId);

        if (fee == null) {
            JOptionPane.showMessageDialog(this, "No fee record found");
            dispose();
            return;
        }

        add(new JLabel("Fee ID:"));
        add(new JLabel(String.valueOf(fee.getFeeId())));

        add(new JLabel("Total Fee:"));
        add(new JLabel(String.valueOf(fee.getTotalFee())));

        add(new JLabel("Paid Amount:"));
        add(new JLabel(String.valueOf(fee.getPaidAmount())));

        add(new JLabel("Due Date:"));
        add(new JLabel(fee.getDueDate()));

        add(new JLabel("Fine:"));
        add(new JLabel(String.valueOf(fee.getFine())));

        add(new JLabel("Status:"));
        add(new JLabel(fee.getStatus()));

        add(new JLabel("Balance Amount:"));
        add(new JLabel(String.valueOf(fee.getBalanceAmount())));
    }
}