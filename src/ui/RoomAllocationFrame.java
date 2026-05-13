package ui;

import dao.RoomDAO;
import model.Room;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class RoomAllocationFrame extends JFrame {

    JTable table;
    DefaultTableModel tableModel;
    JButton viewStudentsButton;

    public RoomAllocationFrame() {
        setTitle("Room Allocation");
        setSize(750, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        String[] columns = {"Room ID", "Room Number", "Capacity", "Occupied", "Available Seats"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        loadRooms();

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        viewStudentsButton = new JButton("View Students in Selected Room");
        viewStudentsButton.addActionListener(e -> openRoomStudents());
        bottomPanel.add(viewStudentsButton);

        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void loadRooms() {
        tableModel.setRowCount(0);

        RoomDAO dao = new RoomDAO();
        List<Room> roomList = dao.getAllRooms();

        for (Room r : roomList) {
            Object[] row = {
                    r.getRoomId(),
                    r.getRoomNumber(),
                    r.getCapacity(),
                    r.getOccupied(),
                    r.getAvailableSeats()
            };
            tableModel.addRow(row);
        }
    }

    private void openRoomStudents() {
        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a room");
            return;
        }

        int roomId = (int) tableModel.getValueAt(selectedRow, 0);
        String roomNumber = (String) tableModel.getValueAt(selectedRow, 1);

        new RoomStudentsFrame(roomId, roomNumber);
    }
}