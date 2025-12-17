package hotelmanagementsystem;

import javax.swing.*;
import java.sql.*;
import java.awt.event.*;
import java.awt.*;

public class Reception extends JFrame {

    private JPanel contentPane;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Reception().setVisible(true);
        });
    }
    
    public Reception() {
        setTitle("Reception");
        setBounds(530, 200, 850, 570);
        contentPane = new JPanel();
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        // Load and display background image
        ImageIcon backgroundIcon = new ImageIcon(ClassLoader.getSystemResource("icons/fourth.jpg"));
        Image scaledImage = backgroundIcon.getImage().getScaledInstance(500, 500, Image.SCALE_DEFAULT);
        ImageIcon scaledBackgroundIcon = new ImageIcon(scaledImage);
        JLabel backgroundImage = new JLabel(scaledBackgroundIcon);
        backgroundImage.setBounds(250, 30, 500, 470);
        add(backgroundImage);
        
        // Create navigation buttons
        String[] buttonLabels = {
            "New Customer Form", "Room", "Department", "All Employee Info", 
            "Customer Info", "Manager Info", "Check Out", "Update Check Status", 
            "Update Room Status", "Pick up Service", "Search Room", "Log Out"
        };
        
        // Create and add buttons with consistent styling
        for (int i = 0; i < buttonLabels.length; i++) {
            JButton button = createStyledButton(buttonLabels[i], 10, 30 + (i * 40), 200, 30);
            contentPane.add(button);
            
            // Add action listeners to each button
            final int index = i;
            button.addActionListener(e -> handleButtonClick(index));
        }
        
        // Set frame properties
        getContentPane().setBackground(Color.WHITE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setVisible(true);
    }
    
    // Helper method to create consistently styled buttons
    private JButton createStyledButton(String text, int x, int y, int width, int height) {
        JButton button = new JButton(text);
        button.setBounds(x, y, width, height);
        button.setBackground(Color.BLACK);
        button.setForeground(Color.BLACK);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        return button;
    }
    
    // Handle button clicks based on index
    private void handleButtonClick(int index) {
        try {
            setVisible(false);
            switch (index) {
                case 0: // New Customer Form
                    new NewCustomer().setVisible(true);
                    break;
                case 1: // Room
                    new Room().setVisible(true);
                    break;
                case 2: // Department
                    new Department().setVisible(true);
                    break;
                case 3: // All Employee Info
                    new Employee().setVisible(true);
                    break;
                case 4: // Customer Info
                    new CustomerInfo().setVisible(true);
                    break;
                case 5: // Manager Info
                    new ManagerInfo().setVisible(true);
                    break;
                case 6: // Check Out
                    new CheckOut().setVisible(true);
                    break;
                case 7: // Update Check Status
                    new UpdateCheck().setVisible(true);
                    break;
                case 8: // Update Room Status
                    new UpdateRoom().setVisible(true);
                    break;
                case 9: // Pick up Service
                    new PickUp().setVisible(true);
                    break;
                case 10: // Search Room
                    new SearchRoom().setVisible(true);
                    break;
                case 11: // Log Out
                    new Login().setVisible(true);
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
            // Show error message to user
            JOptionPane.showMessageDialog(this, 
                "Error: " + e.getMessage(), 
                "Operation Failed", 
                JOptionPane.ERROR_MESSAGE);
            setVisible(true); // Make this frame visible again if there's an error
        }
    }
}