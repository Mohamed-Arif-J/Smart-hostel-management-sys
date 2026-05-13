package ui;

import dao.StudentDAO;
import model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ViewStudentsFrame extends JFrame {

    JTable table;
    DefaultTableModel tableModel;
    JButton refreshButton;
    JButton updateButton;
    JButton deleteButton;

    public ViewStudentsFrame() {
        setTitle("View Students");
        setSize(900, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        String[] columns = {"Student ID", "Name", "Department", "Phone", "Email", "Room Number"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        loadStudents();

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        refreshButton = new JButton("Refresh");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");

        buttonPanel.add(refreshButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);

        add(buttonPanel, BorderLayout.SOUTH);

        refreshButton.addActionListener(e -> loadStudents());
        updateButton.addActionListener(e -> updateSelectedStudent());
        deleteButton.addActionListener(e -> deleteSelectedStudent());

        setVisible(true);
    }

    private void loadStudents() {
        tableModel.setRowCount(0);

        StudentDAO dao = new StudentDAO();
        List<Student> studentList = dao.getAllStudents();

        for (Student s : studentList) {
            Object[] row = {
                    s.getStudentId(),
                    s.getName(),
                    s.getDepartment(),
                    s.getPhone(),
                    s.getEmail(),
                    s.getRoomNumber()
            };
            tableModel.addRow(row);
        }
    }

    private void updateSelectedStudent() {
        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student");
            return;
        }

        int studentId = (int) tableModel.getValueAt(selectedRow, 0);
        String currentName = (String) tableModel.getValueAt(selectedRow, 1);
        String currentDepartment = (String) tableModel.getValueAt(selectedRow, 2);
        String currentPhone = (String) tableModel.getValueAt(selectedRow, 3);
        String currentEmail = (String) tableModel.getValueAt(selectedRow, 4);

        String name = JOptionPane.showInputDialog(this, "Enter Name:", currentName);
        String department = JOptionPane.showInputDialog(this, "Enter Department:", currentDepartment);
        String phone = JOptionPane.showInputDialog(this, "Enter Phone:", currentPhone);
        String email = JOptionPane.showInputDialog(this, "Enter Email:", currentEmail);

        if (name == null || department == null || phone == null || email == null) {
            return;
        }

        StudentDAO dao = new StudentDAO();
        boolean success = dao.updateStudent(studentId, name, department, phone, email);

        if (success) {
            JOptionPane.showMessageDialog(this, "Student updated successfully");
            loadStudents();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update student");
        }
    }

    private void deleteSelectedStudent() {
        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student");
            return;
        }

        int studentId = (int) tableModel.getValueAt(selectedRow, 0);
        String studentName = (String) tableModel.getValueAt(selectedRow, 1);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete " + studentName + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        StudentDAO dao = new StudentDAO();
        boolean success = dao.deleteStudent(studentId);

        if (success) {
            JOptionPane.showMessageDialog(this, "Student deleted successfully");
            loadStudents();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to delete student");
        }
    }
}