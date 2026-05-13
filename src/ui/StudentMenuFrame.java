package ui;

import dao.MenuDAO;
import model.Menu;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class StudentMenuFrame extends JFrame {

    public StudentMenuFrame() {
        setTitle("Today's Menu");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel("Today's Menu", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        add(heading, BorderLayout.NORTH);

        JTextArea menuArea = new JTextArea();
        menuArea.setEditable(false);
        menuArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        MenuDAO dao = new MenuDAO();
        List<Menu> menuList = dao.getTodayMenu();

        if (menuList.isEmpty()) {
            menuArea.setText("No menu added for today.");
        } else {
            StringBuilder sb = new StringBuilder();

            for (Menu m : menuList) {
                sb.append(m.getMealType()).append(":\n");
                sb.append(m.getItems()).append("\n\n");
            }

            menuArea.setText(sb.toString());
        }

        add(new JScrollPane(menuArea), BorderLayout.CENTER);

        setVisible(true);
    }
}