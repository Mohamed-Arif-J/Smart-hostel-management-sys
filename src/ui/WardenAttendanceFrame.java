package ui;

import dao.AttendanceDAO;
import model.AttendanceRecord;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class WardenAttendanceFrame extends JFrame {

    private JLabel totalLabel;
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton refreshButton;
    private JPanel graphPanel;
    private AttendanceGraphPanel barGraphPanel;
    private AttendancePieChartPanel pieChartPanel;
    private Timer animationTimer;
    private int currentAnimationStep = 0;
    private int maxAnimationSteps = 30;
    private int todayTotal = 0;
    private Map<String, Integer> departmentStats = new HashMap<>();

    public WardenAttendanceFrame() {
        setTitle("Daily Attendance - Analytics Dashboard");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(236, 240, 241));

        // Header panel with gradient background
        JPanel headerPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gradient = new GradientPaint(0, 0, new Color(41, 128, 185), getWidth(), 0, new Color(52, 152, 219));
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            }
        };
        headerPanel.setPreferredSize(new Dimension(getWidth(), 80));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        headerPanel.setOpaque(false);

        totalLabel = new JLabel("Total Attendance Today: 0", JLabel.CENTER);
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        totalLabel.setForeground(Color.WHITE);
        headerPanel.add(totalLabel, BorderLayout.CENTER);

        add(headerPanel, BorderLayout.NORTH);

        // Main content panel with graphs and table
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(236, 240, 241));

        // Graphs panel
        graphPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        graphPanel.setBackground(new Color(236, 240, 241));
        graphPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        barGraphPanel = new AttendanceGraphPanel("Department-wise Attendance");
        pieChartPanel = new AttendancePieChartPanel("Attendance Distribution");
        
        graphPanel.add(barGraphPanel);
        graphPanel.add(pieChartPanel);

        mainPanel.add(graphPanel, BorderLayout.NORTH);

        // Table panel
        String[] columns = {"Attendance ID", "Student ID", "Student Name", "Department", "Date", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        table.getTableHeader().setBackground(new Color(41, 128, 185));
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Bottom panel with styled refresh button
        refreshButton = createStyledButton("Refresh Data", "🔄");
        refreshButton.addActionListener(e -> {
            currentAnimationStep = 0;
            loadAttendanceData();
        });

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.setBackground(new Color(236, 240, 241));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        bottomPanel.add(refreshButton);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);

        // Initialize animation timer
        animationTimer = new Timer(50, e -> {
            currentAnimationStep++;
            if (currentAnimationStep <= maxAnimationSteps) {
                barGraphPanel.repaint();
                pieChartPanel.repaint();
            } else {
                animationTimer.stop();
            }
        });

        loadAttendanceData();

        setVisible(true);
    }

    private void loadAttendanceData() {
        AttendanceDAO dao = new AttendanceDAO();

        todayTotal = dao.getTodayAttendanceCount();
        totalLabel.setText("Total Attendance Today: " + todayTotal);

        tableModel.setRowCount(0);
        departmentStats.clear();

        List<AttendanceRecord> records = dao.getTodayAttendanceRecords();

        for (AttendanceRecord r : records) {
            Object[] row = {
                    r.getAttendanceId(),
                    r.getStudentId(),
                    r.getStudentName(),
                    r.getDepartment(),
                    r.getDate(),
                    r.getStatus()
            };
            tableModel.addRow(row);
            
            // Count by department
            String dept = r.getDepartment();
            departmentStats.put(dept, departmentStats.getOrDefault(dept, 0) + 1);
        }

        // Start animation
        animationTimer.start();
    }

    private JButton createStyledButton(String text, String icon) {
        JButton button = new JButton("<html><center><font size='4'>" + icon + "</font><br>" + text + "</center></html>") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                g2d.setColor(new Color(46, 204, 113));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                
                super.paintComponent(g);
            }
            
            @Override
            public void setContentAreaFilled(boolean b) {}
        };
        
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(120, 50));
        button.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(46, 204, 113).brighter());
                button.repaint();
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(46, 204, 113));
                button.repaint();
            }
        });
        
        return button;
    }

    // Animated Bar Graph Panel
    private class AttendanceGraphPanel extends JPanel {
        private String title;
        private final Color[] colors = {
            new Color(52, 152, 219),   // Blue
            new Color(46, 204, 113),   // Green
            new Color(241, 196, 15),   // Yellow
            new Color(231, 76, 60),    // Red
            new Color(155, 89, 182),   // Purple
            new Color(230, 126, 34)    // Orange
        };

        public AttendanceGraphPanel(String title) {
            this.title = title;
            setBackground(Color.WHITE);
            setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(41, 128, 185), 2), title));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (departmentStats.isEmpty()) return;

            int padding = 40;
            int graphWidth = getWidth() - 2 * padding;
            int graphHeight = getHeight() - 2 * padding - 30;
            int barWidth = graphWidth / Math.max(departmentStats.size(), 1);
            int maxValue = departmentStats.values().stream().mapToInt(Integer::intValue).max().orElse(1);

            // Draw axes
            g2d.setColor(Color.BLACK);
            g2d.drawLine(padding, getHeight() - padding - 30, padding + graphWidth, getHeight() - padding - 30);
            g2d.drawLine(padding, padding, padding, getHeight() - padding - 30);

            // Draw bars with animation
            int colorIndex = 0;
            int x = padding + 10;
            
            for (Map.Entry<String, Integer> entry : departmentStats.entrySet()) {
                int barHeight = (int) ((double) entry.getValue() / maxValue * graphHeight);
                int animatedHeight = (int) (barHeight * ((double) currentAnimationStep / maxAnimationSteps));
                
                g2d.setColor(colors[colorIndex % colors.length]);
                g2d.fillRect(x, getHeight() - padding - 30 - animatedHeight, barWidth - 20, animatedHeight);
                
                // Draw value on top of bar
                if (currentAnimationStep >= maxAnimationSteps) {
                    g2d.setColor(Color.BLACK);
                    g2d.setFont(new Font("Segoe UI", Font.BOLD, 12));
                    String valueText = String.valueOf(entry.getValue());
                    FontMetrics fm = g2d.getFontMetrics();
                    int textWidth = fm.stringWidth(valueText);
                    g2d.drawString(valueText, x + (barWidth - 20 - textWidth) / 2, getHeight() - padding - 30 - barHeight - 5);
                }
                
                // Draw department name
                g2d.setColor(Color.BLACK);
                g2d.setFont(new Font("Segoe UI", Font.PLAIN, 10));
                String deptName = entry.getKey();
                if (deptName.length() > 8) {
                    deptName = deptName.substring(0, 7) + "...";
                }
                FontMetrics fm = g2d.getFontMetrics();
                int textWidth = fm.stringWidth(deptName);
                g2d.drawString(deptName, x + (barWidth - 20 - textWidth) / 2, getHeight() - padding - 10);
                
                x += barWidth;
                colorIndex++;
            }
        }
    }

    // Animated Pie Chart Panel
    private class AttendancePieChartPanel extends JPanel {
        private String title;
        private final Color[] colors = {
            new Color(52, 152, 219),   // Blue
            new Color(46, 204, 113),   // Green
            new Color(241, 196, 15),   // Yellow
            new Color(231, 76, 60),    // Red
            new Color(155, 89, 182),   // Purple
            new Color(230, 126, 34)    // Orange
        };

        public AttendancePieChartPanel(String title) {
            this.title = title;
            setBackground(Color.WHITE);
            setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(41, 128, 185), 2), title));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (departmentStats.isEmpty()) return;

            int centerX = getWidth() / 2;
            int centerY = (getHeight() - 30) / 2;
            int radius = Math.min(getWidth(), getHeight() - 60) / 3;

            double total = departmentStats.values().stream().mapToInt(Integer::intValue).sum();
            double currentAngle = -90; // Start from top
            int colorIndex = 0;
            int legendY = 20;

            for (Map.Entry<String, Integer> entry : departmentStats.entrySet()) {
                double sliceAngle = (entry.getValue() / total) * 360;
                double animatedAngle = sliceAngle * ((double) currentAnimationStep / maxAnimationSteps);
                
                // Draw pie slice
                g2d.setColor(colors[colorIndex % colors.length]);
                g2d.fillArc(centerX - radius, centerY - radius, 2 * radius, 2 * radius, 
                           (int) currentAngle, (int) animatedAngle);
                
                // Draw legend
                if (currentAnimationStep >= maxAnimationSteps) {
                    g2d.setColor(colors[colorIndex % colors.length]);
                    g2d.fillRect(10, legendY, 15, 15);
                    
                    g2d.setColor(Color.BLACK);
                    g2d.setFont(new Font("Segoe UI", Font.PLAIN, 11));
                    String legendText = entry.getKey() + " (" + entry.getValue() + ")";
                    g2d.drawString(legendText, 30, legendY + 12);
                    
                    // Draw percentage on slice
                    double percentage = (entry.getValue() / total) * 100;
                    double labelAngle = Math.toRadians(currentAngle + sliceAngle / 2);
                    int labelX = (int) (centerX + radius * 0.7 * Math.cos(labelAngle));
                    int labelY = (int) (centerY + radius * 0.7 * Math.sin(labelAngle));
                    
                    g2d.setColor(Color.WHITE);
                    g2d.setFont(new Font("Segoe UI", Font.BOLD, 10));
                    String percentText = String.format("%.1f%%", percentage);
                    FontMetrics fm = g2d.getFontMetrics();
                    g2d.drawString(percentText, labelX - fm.stringWidth(percentText) / 2, labelY);
                }
                
                currentAngle += sliceAngle;
                legendY += 20;
                colorIndex++;
            }
        }
    }
}