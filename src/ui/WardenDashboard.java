package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class WardenDashboard extends JFrame implements ActionListener {

    JButton addStudentButton;
    JButton viewStudentsButton;
    JButton roomAllocationButton;
    JButton complaintsButton;
    JButton attendanceButton;
    JButton logoutButton;

    // Color scheme
    private static final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private static final Color SECONDARY_COLOR = new Color(52, 152, 219);
    private static final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private static final Color WARNING_COLOR = new Color(241, 196, 15);
    private static final Color DANGER_COLOR = new Color(231, 76, 60);
    private static final Color INFO_COLOR = new Color(52, 152, 219);
    private static final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private static final Color TEXT_COLOR = new Color(44, 62, 80);
    private static final Color WHITE = Color.WHITE;

    public WardenDashboard() {
        setTitle("Warden Dashboard");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(BACKGROUND_COLOR);

        // Header panel with gradient background
        JPanel headerPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gradient = new GradientPaint(0, 0, PRIMARY_COLOR, getWidth(), 0, SECONDARY_COLOR);
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        headerPanel.setPreferredSize(new Dimension(getWidth(), 80));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel heading = new JLabel("Warden Dashboard", JLabel.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 28));
        heading.setForeground(WHITE);
        heading.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        headerPanel.add(heading, BorderLayout.CENTER);

        add(headerPanel, BorderLayout.NORTH);

        // Main button panel with better spacing
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        // Create styled buttons with icons
        addStudentButton = createStyledButton("Add Student", "➕", SUCCESS_COLOR);
        viewStudentsButton = createStyledButton("View Students", "👥", INFO_COLOR);
        roomAllocationButton = createStyledButton("Room Allocation", "🏠", WARNING_COLOR);
        complaintsButton = createStyledButton("Complaints", "📋", DANGER_COLOR);
        attendanceButton = createStyledButton("Daily Attendance", "📊", PRIMARY_COLOR);
        logoutButton = createStyledButton("Logout", "🚪", new Color(149, 165, 166));

        addStudentButton.addActionListener(this);
        viewStudentsButton.addActionListener(this);
        roomAllocationButton.addActionListener(this);
        complaintsButton.addActionListener(this);
        attendanceButton.addActionListener(this);
        logoutButton.addActionListener(this);

        // Add buttons to grid
        gbc.gridx = 0; gbc.gridy = 0;
        mainPanel.add(addStudentButton, gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        mainPanel.add(viewStudentsButton, gbc);
        gbc.gridx = 0; gbc.gridy = 1;
        mainPanel.add(roomAllocationButton, gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        mainPanel.add(complaintsButton, gbc);
        gbc.gridx = 0; gbc.gridy = 2;
        mainPanel.add(attendanceButton, gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        mainPanel.add(logoutButton, gbc);

        add(mainPanel, BorderLayout.CENTER);

        // Make window responsive
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                updateButtonSizes();
            }
        });

        setVisible(true);
    }

    private JButton createStyledButton(String text, String icon, Color color) {
        JButton button = new JButton("<html><center><font size='6'>" + icon + "</font><br>" + text + "</center></html>") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Draw rounded rectangle
                g2d.setColor(color);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                
                super.paintComponent(g);
            }
            
            @Override
            public void setContentAreaFilled(boolean b) {
                // Do nothing to prevent default filling
            }
        };
        
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(200, 120));
        button.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Add hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.brighter());
                button.repaint();
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
                button.repaint();
            }
        });
        
        return button;
    }

    private void updateButtonSizes() {
        int width = Math.max(150, (getWidth() - 120) / 2);
        int height = Math.max(100, (getHeight() - 200) / 3);
        
        JButton[] buttons = {addStudentButton, viewStudentsButton, roomAllocationButton, complaintsButton, attendanceButton, logoutButton};
        for (JButton button : buttons) {
            if (button != null) {
                button.setPreferredSize(new Dimension(width, Math.min(height, 120)));
            }
        }
        revalidate();
        repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addStudentButton) {
            new AddStudentFrame();
        } else if (e.getSource() == viewStudentsButton) {
            new ViewStudentsFrame();
        } else if (e.getSource() == roomAllocationButton) {
            new RoomAllocationFrame();
        } else if (e.getSource() == complaintsButton) {
            new WardenComplaintFrame();
        } else if (e.getSource() == attendanceButton) {
            new WardenAttendanceFrame();
        } else if (e.getSource() == logoutButton) {
            dispose();
            new LoginFrame();
        }
    }
}