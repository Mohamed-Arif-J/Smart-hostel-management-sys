package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.plaf.basic.BasicButtonUI;

public class StudentDashboard extends JFrame implements ActionListener {

    private String username;

    JButton attendanceButton;
    JButton messTicketButton;
    JButton feesButton;
    JButton complaintButton;
    JButton viewMenuButton;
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

    public StudentDashboard(String username) {
        this.username = username;

        setTitle("Student Dashboard");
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

        JLabel heading = new JLabel("Welcome Student - " + username, JLabel.CENTER);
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
        attendanceButton = createStyledButton("Mark Attendance", "✓", SUCCESS_COLOR);
        messTicketButton = createStyledButton("Generate Mess Ticket", "🎫", INFO_COLOR);
        feesButton = createStyledButton("View Fees", "💰", WARNING_COLOR);
        complaintButton = createStyledButton("Register Complaint", "⚠", DANGER_COLOR);
        viewMenuButton = createStyledButton("View Today's Menu", "🍽️", PRIMARY_COLOR);
        logoutButton = createStyledButton("Logout", "🚪", new Color(149, 165, 166));

        attendanceButton.addActionListener(this);
        messTicketButton.addActionListener(this);
        feesButton.addActionListener(this);
        complaintButton.addActionListener(this);
        viewMenuButton.addActionListener(this);
        logoutButton.addActionListener(this);

        // Add buttons to grid
        gbc.gridx = 0; gbc.gridy = 0;
        mainPanel.add(attendanceButton, gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        mainPanel.add(messTicketButton, gbc);
        gbc.gridx = 0; gbc.gridy = 1;
        mainPanel.add(feesButton, gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        mainPanel.add(complaintButton, gbc);
        gbc.gridx = 0; gbc.gridy = 2;
        mainPanel.add(viewMenuButton, gbc);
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
        
        JButton[] buttons = {attendanceButton, messTicketButton, feesButton, complaintButton, viewMenuButton, logoutButton};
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
        if (e.getSource() == attendanceButton) {
            new StudentAttendanceFrame(username);
        } else if (e.getSource() == messTicketButton) {
            new MessTicketFrame(username);
        } else if (e.getSource() == feesButton) {
            new StudentFeesFrame(username);
        } else if (e.getSource() == complaintButton) {
            new StudentComplaintFrame(username);
        } else if (e.getSource() == viewMenuButton) {
            new StudentMenuFrame();
        } else if (e.getSource() == logoutButton) {
            dispose();
            new LoginFrame();
        }
    }
}