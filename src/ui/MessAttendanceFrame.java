package ui;

import dao.AttendanceDAO;
import model.AttendanceRecord;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MessAttendanceFrame extends JFrame {

    private JLabel totalLabel;
    private JTable table;
    private DefaultTableModel tableModel;

    public MessAttendanceFrame() {
        setTitle("Today's Attendance");
        setSize(850, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        totalLabel = new JLabel("Total Attendance Today: 0", JLabel.CENTER);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(totalLabel, BorderLayout.NORTH);

        String[] columns = {"Attendance ID", "Student ID", "Student Name", "Department", "Date", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        add(new JScrollPane(table), BorderLayout.CENTER);

        loadAttendance();

        setVisible(true);
    }

    private void loadAttendance() {
        AttendanceDAO dao = new AttendanceDAO();

        int total = dao.getTodayAttendanceCount();
        totalLabel.setText("Total Attendance Today: " + total);

        tableModel.setRowCount(0);
        List<AttendanceRecord> records = dao.getTodayAttendanceRecords();

        for (AttendanceRecord r : records) {
            tableModel.addRow(new Object[]{
                    r.getAttendanceId(),
                    r.getStudentId(),
                    r.getStudentName(),
                    r.getDepartment(),
                    r.getDate(),
                    r.getStatus()
            });
        }
    }
}