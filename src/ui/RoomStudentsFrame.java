package ui;

import dao.StudentDAO;
import model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class RoomStudentsFrame extends JFrame {

    private int roomId;
    private String roomNumber;
    private JTable table;
    private DefaultTableModel tableModel;

    public RoomStudentsFrame(int roomId, String roomNumber) {
        this.roomId = roomId;
        this.roomNumber = roomNumber;

        setTitle("Students in Room " + roomNumber);
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel("Students in Room " + roomNumber, JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        add(heading, BorderLayout.NORTH);

        String[] columns = {"Student ID", "Name", "Department", "Phone", "Email", "Room Number"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        add(new JScrollPane(table), BorderLayout.CENTER);

        loadStudents();

        setVisible(true);
    }

    private void loadStudents() {
        tableModel.setRowCount(0);

        StudentDAO dao = new StudentDAO();
        List<Student> students = dao.getStudentsByRoomId(roomId);

        for (Student s : students) {
            tableModel.addRow(new Object[]{
                    s.getStudentId(),
                    s.getName(),
                    s.getDepartment(),
                    s.getPhone(),
                    s.getEmail(),
                    s.getRoomNumber()
            });
        }
    }
}