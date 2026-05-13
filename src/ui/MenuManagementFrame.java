package ui;

import dao.MenuDAO;

import javax.swing.*;
import java.awt.*;

public class MenuManagementFrame extends JFrame {

    private JComboBox<String> mealComboBox;
    private JTextArea itemsArea;
    private JButton saveButton;

    public MenuManagementFrame() {
        setTitle("Menu Management");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel("Manage Daily Menu", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        add(heading, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(4, 1, 10, 10));

        mealComboBox = new JComboBox<>(new String[]{"Breakfast", "Lunch", "Dinner"});
        itemsArea = new JTextArea(6, 20);

        formPanel.add(new JLabel("Select Meal Type:"));
        formPanel.add(mealComboBox);
        formPanel.add(new JLabel("Menu Items:"));
        formPanel.add(new JScrollPane(itemsArea));

        add(formPanel, BorderLayout.CENTER);

        saveButton = new JButton("Save Menu");
        saveButton.addActionListener(e -> saveMenu());
        add(saveButton, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void saveMenu() {
        String mealType = (String) mealComboBox.getSelectedItem();
        String items = itemsArea.getText().trim();

        if (items.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter menu items");
            return;
        }

        MenuDAO dao = new MenuDAO();
        boolean success = dao.addMenu(mealType, items);

        if (success) {
            JOptionPane.showMessageDialog(this, "Menu saved successfully");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to save menu");
        }
    }
}
