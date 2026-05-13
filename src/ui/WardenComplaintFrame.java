package ui;

import dao.ComplaintDAO;
import model.Complaint;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class WardenComplaintFrame extends JFrame {

    private JTable table;
    private DefaultTableModel tableModel;
    private JButton resolveButton;
    private JButton refreshButton;

    public WardenComplaintFrame() {
        setTitle("Complaint Management");
        setSize(900, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        String[] columns = {"Complaint ID", "Raised By Role", "Raised By ID", "Title", "Description", "Status", "Created At"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        loadComplaints();

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        resolveButton = new JButton("Mark as Resolved");
        refreshButton = new JButton("Refresh");

        buttonPanel.add(resolveButton);
        buttonPanel.add(refreshButton);

        add(buttonPanel, BorderLayout.SOUTH);

        resolveButton.addActionListener(e -> markResolved());
        refreshButton.addActionListener(e -> loadComplaints());

        setVisible(true);
    }

    private void loadComplaints() {
        tableModel.setRowCount(0);

        ComplaintDAO dao = new ComplaintDAO();
        List<Complaint> complaints = dao.getAllComplaints();

        for (Complaint c : complaints) {
            Object[] row = {
                    c.getComplaintId(),
                    c.getRaisedByRole(),
                    c.getRaisedById(),
                    c.getTitle(),
                    c.getDescription(),
                    c.getStatus(),
                    c.getCreatedAt()
            };
            tableModel.addRow(row);
        }
    }

    private void markResolved() {
        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a complaint");
            return;
        }

        int complaintId = (int) tableModel.getValueAt(selectedRow, 0);
        String status = (String) tableModel.getValueAt(selectedRow, 5);

        if ("Resolved".equalsIgnoreCase(status)) {
            JOptionPane.showMessageDialog(this, "Complaint is already resolved");
            return;
        }

        ComplaintDAO dao = new ComplaintDAO();
        boolean success = dao.resolveComplaint(complaintId);

        if (success) {
            JOptionPane.showMessageDialog(this, "Complaint marked as resolved");
            loadComplaints();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update complaint");
        }
    }
}