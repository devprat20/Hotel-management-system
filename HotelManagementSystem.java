/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hotelmanagementsystem;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class HotelManagementSystem extends JFrame implements ActionListener {
    JLabel l1;
    JButton b1;
    
    public HotelManagementSystem() {
        // Get screen dimensions
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = (int) screenSize.getWidth();
        int screenHeight = (int) screenSize.getHeight();
        
        // Set frame to fullscreen or near-fullscreen size
        setSize(screenWidth - 50, screenHeight - 100);
        setLocationRelativeTo(null); // Center the frame on screen
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Hotel Management System");
        
        // Create components
        b1 = new JButton("Next");
            
        b1.setBackground(Color.WHITE);
        b1.setForeground(Color.BLACK);
        b1.setFont(new Font("serif", Font.BOLD, 18));
        b1.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
        // Load and scale image relative to frame size
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/taj.jpg"));
        Image i3 = i1.getImage().getScaledInstance(getWidth(), getHeight(), Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(i3);
        l1 = new JLabel(i2);
        l1.setBounds(0, 0, getWidth(), getHeight());
            
        // Create title panel with gradient background for better visibility
        JPanel titlePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                Color color1 = new Color(0, 0, 0, 160);
                Color color2 = new Color(0, 0, 0, 0);
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, this.getHeight(), color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, this.getWidth(), this.getHeight());
            }
        };
        titlePanel.setOpaque(false);
        titlePanel.setLayout(null);
        titlePanel.setBounds(0, 0, getWidth(), 150);
        
        // Create and position title - with adjusted font size and improved visibility
        JLabel lid = new JLabel("HOTEL MANAGEMENT SYSTEM");
        // Adjust font size to ensure text fits
        int fontSize = Math.min(screenWidth / 25, 60); 
        lid.setFont(new Font("serif", Font.BOLD, fontSize));
        lid.setForeground(Color.BLACK); 
        
        // Center the title
        FontMetrics metrics = lid.getFontMetrics(lid.getFont());
        int titleWidth = metrics.stringWidth("HOTEL MANAGEMENT SYSTEM");
        int x = (getWidth() - titleWidth) / 2;
        lid.setBounds(x, 40, titleWidth + 20, fontSize + 10);
        
        // Add a subtle shadow effect to the title for better readability
        JLabel lidShadow = new JLabel("HOTEL MANAGEMENT SYSTEM");
        lidShadow.setFont(new Font("serif", Font.BOLD, fontSize));
        lidShadow.setForeground(new Color(0, 0, 0, 128));
        lidShadow.setBounds(x + 2, 42, titleWidth + 20, fontSize + 10);
        
        titlePanel.add(lidShadow);
        titlePanel.add(lid);
        l1.add(titlePanel);
            
        // Position button in a more visually balanced location
        int buttonWidth = 180;
        int buttonHeight = 60;
        int buttonX = getWidth() - buttonWidth - 50; 
        int buttonY = getHeight() - buttonHeight - 50;
        b1.setBounds(buttonX, buttonY, buttonWidth, buttonHeight);
        
        // Add a glow effect to the button
        b1.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0, 0, 0, 100), 1),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
            
        l1.add(b1);
        add(l1);
         
        b1.addActionListener(this);
        
        // Add component listener to handle resize events
        addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                // Update image size
                Image resizedImg = i1.getImage().getScaledInstance(getWidth(), getHeight(), Image.SCALE_DEFAULT);
                l1.setIcon(new ImageIcon(resizedImg));
                l1.setBounds(0, 0, getWidth(), getHeight());
                
                // Update title panel size
                titlePanel.setBounds(0, 0, getWidth(), 150);
                
                // Recenter the title
                FontMetrics metrics = lid.getFontMetrics(lid.getFont());
                int newTitleWidth = metrics.stringWidth("HOTEL MANAGEMENT SYSTEM");
                int newX = (getWidth() - newTitleWidth) / 2;
                lid.setBounds(newX, 40, newTitleWidth + 20, fontSize + 10);
                lidShadow.setBounds(newX + 2, 42, newTitleWidth + 20, fontSize + 10);
                
                // Reposition button
                int newButtonX = getWidth() - buttonWidth - 50;
                int newButtonY = getHeight() - buttonHeight - 50;
                b1.setBounds(newButtonX, newButtonY, buttonWidth, buttonHeight);
            }
        });
        
        // Make the frame fullscreen or maximize it
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        new Login().setVisible(true);
        this.setVisible(false);
    }
    
    public static void main(String[] args) {
        try {
            // Set look and feel to system default
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new HotelManagementSystem();
            }
        });
    }
}