package ui;

import dao.AttendanceDAO;
import dao.StudentDAO;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class StudentAttendanceFrame extends JFrame {

    private String username;

    public StudentAttendanceFrame(String username) {
        this.username = username;

        setTitle("Mark Attendance");
        setSize(450, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel heading = new JLabel("Student Attendance", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel dateLabel = new JLabel("Today's Date: " + LocalDate.now(), JLabel.CENTER);

        JButton markButton = new JButton("Mark Present");

        add(heading, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        centerPanel.add(dateLabel);
        centerPanel.add(markButton);
        add(centerPanel, BorderLayout.CENTER);

        markButton.addActionListener(e -> markAttendance());

        setVisible(true);
    }

    private void markAttendance() {
        StudentDAO studentDAO = new StudentDAO();
        AttendanceDAO attendanceDAO = new AttendanceDAO();

        int studentId = studentDAO.getStudentIdByUsername(username);

        if (studentId == -1) {
            JOptionPane.showMessageDialog(this, "Student not found");
            return;
        }

        if (studentDAO.hasMarkedAttendanceToday(studentId)) {
            JOptionPane.showMessageDialog(this, "Attendance already marked for today");
            return;
        }

        boolean success = attendanceDAO.markAttendance(studentId);

        if (success) {
            JOptionPane.showMessageDialog(this, "Attendance marked successfully");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to mark attendance");
        }
    }
}