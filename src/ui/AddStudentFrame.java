package ui;

import dao.RoomDAO;
import dao.StudentDAO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

public class AddStudentFrame extends JFrame implements ActionListener {

    JTextField nameField, deptField, phoneField, emailField, usernameField;
    JPasswordField passwordField;
    JComboBox<String> roomComboBox;
    JButton saveButton;

    private Map<String, Integer> roomMap;

    public AddStudentFrame() {
        setTitle("Add Student");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(8, 2, 10, 10));

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Department:"));
        deptField = new JTextField();
        add(deptField);

        add(new JLabel("Phone:"));
        phoneField = new JTextField();
        add(phoneField);

        add(new JLabel("Email:"));
        emailField = new JTextField();
        add(emailField);

        add(new JLabel("Username:"));
        usernameField = new JTextField();
        add(usernameField);

        add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        add(passwordField);

        add(new JLabel("Room Number:"));
        roomComboBox = new JComboBox<>();
        loadRooms();
        add(roomComboBox);

        add(new JLabel(""));
        saveButton = new JButton("Save Student");
        saveButton.addActionListener(this);
        add(saveButton);

        setVisible(true);
    }

    private void loadRooms() {
        roomComboBox.removeAllItems();
        roomComboBox.addItem("Select Room");

        RoomDAO roomDAO = new RoomDAO();
        roomMap = roomDAO.getAvailableRooms();

        for (String roomNumber : roomMap.keySet()) {
            roomComboBox.addItem(roomNumber);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String name = nameField.getText().trim();
        String department = deptField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        String selectedRoom = (String) roomComboBox.getSelectedItem();

        if (name.isEmpty() || department.isEmpty() || phone.isEmpty() || email.isEmpty()
                || username.isEmpty() || password.isEmpty() || selectedRoom.equals("Select Room")) {
            JOptionPane.showMessageDialog(this, "Please fill all fields");
            return;
        }

        int roomId = roomMap.get(selectedRoom);

        StudentDAO dao = new StudentDAO();
        String result = dao.addStudent(name, department, phone, email, username, password, roomId);

        if (result.equals("Success")) {
            JOptionPane.showMessageDialog(this, "Student added successfully");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, result);
        }
    }
}