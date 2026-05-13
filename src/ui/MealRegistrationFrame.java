package ui;

import dao.MessTicketDAO;
import model.MealTicketRecord;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MealRegistrationFrame extends JFrame {

    private JLabel breakfastLabel;
    private JLabel lunchLabel;
    private JLabel dinnerLabel;
    private JComboBox<String> mealComboBox;
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton loadButton;

    public MealRegistrationFrame() {
        setTitle("Meal Registrations");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new GridLayout(2, 1));

        JPanel countPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        breakfastLabel = new JLabel("Breakfast: 0", JLabel.CENTER);
        lunchLabel = new JLabel("Lunch: 0", JLabel.CENTER);
        dinnerLabel = new JLabel("Dinner: 0", JLabel.CENTER);

        countPanel.add(breakfastLabel);
        countPanel.add(lunchLabel);
        countPanel.add(dinnerLabel);

        JPanel filterPanel = new JPanel();
        mealComboBox = new JComboBox<>(new String[]{"Breakfast", "Lunch", "Dinner"});
        loadButton = new JButton("Load Students");
        filterPanel.add(new JLabel("Select Meal: "));
        filterPanel.add(mealComboBox);
        filterPanel.add(loadButton);

        topPanel.add(countPanel);
        topPanel.add(filterPanel);

        add(topPanel, BorderLayout.NORTH);

        String[] columns = {"Ticket ID", "Token Number", "Student ID", "Student Name", "Department"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadButton.addActionListener(e -> loadSelectedMeal());
        loadMealCounts();
        loadSelectedMeal();

        setVisible(true);
    }

    private void loadMealCounts() {
        MessTicketDAO dao = new MessTicketDAO();

        breakfastLabel.setText("Breakfast: " + dao.getMealCount("Breakfast"));
        lunchLabel.setText("Lunch: " + dao.getMealCount("Lunch"));
        dinnerLabel.setText("Dinner: " + dao.getMealCount("Dinner"));
    }

    private void loadSelectedMeal() {
        tableModel.setRowCount(0);

        String mealType = (String) mealComboBox.getSelectedItem();
        MessTicketDAO dao = new MessTicketDAO();
        List<MealTicketRecord> list = dao.getMealRegistrations(mealType);

        for (MealTicketRecord r : list) {
            tableModel.addRow(new Object[]{
                    r.getTicketId(),
                    r.getTokenNumber(),
                    r.getStudentId(),
                    r.getStudentName(),
                    r.getDepartment()
            });
        }
    }
}