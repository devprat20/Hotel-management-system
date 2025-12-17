package hotelmanagementsystem;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Dashboard extends JFrame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Dashboard().setVisible(true);
        });
    }
    
    public Dashboard() {
        super("HOTEL MANAGEMENT SYSTEM");
        
        // Get screen dimensions
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = (int) screenSize.getWidth();
        int screenHeight = (int) screenSize.getHeight();
        
        setForeground(Color.CYAN);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Load and scale background image
        ImageIcon backgroundIcon = new ImageIcon(ClassLoader.getSystemResource("icons/third.jpg"));
        Image scaledImage = backgroundIcon.getImage().getScaledInstance(screenWidth, screenHeight, Image.SCALE_DEFAULT);
        ImageIcon scaledBackgroundIcon = new ImageIcon(scaledImage); 
        JLabel backgroundLabel = new JLabel(scaledBackgroundIcon);
        backgroundLabel.setBounds(0, 0, screenWidth, screenHeight); 
        add(backgroundLabel);
        
       
        JLabel welcomeLabel = new JLabel("THE TAJ GROUP WELCOMES YOU");
        welcomeLabel.setForeground(Color.WHITE);
        int fontSize = Math.min(46, screenWidth/25);
        welcomeLabel.setFont(new Font("Tahoma", Font.BOLD, fontSize));
        welcomeLabel.setBounds(screenWidth/19, screenHeight/15, screenWidth/2, 85);
        backgroundLabel.add(welcomeLabel);
        
        // Create menu bar
        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);
        
        // Hotel Management menu
        JMenu hotelSystem = new JMenu("HOTEL MANAGEMENT");
        hotelSystem.setForeground(Color.BLUE);
        hotelSystem.setFont(new Font("Tahoma", Font.BOLD, 14));
        menuBar.add(hotelSystem);
        
        JMenuItem receptionItem = new JMenuItem("RECEPTION");
        receptionItem.setFont(new Font("Tahoma", Font.PLAIN, 14));
        hotelSystem.add(receptionItem);
        
        receptionItem.addActionListener(e -> {
            try {
                new Reception().setVisible(true);
            } catch(Exception ex) {
                ex.printStackTrace();
            }
        });
        
        // Admin menu
        JMenu adminMenu = new JMenu("ADMIN");
        adminMenu.setForeground(Color.RED);
        adminMenu.setFont(new Font("Tahoma", Font.BOLD, 14));
        menuBar.add(adminMenu);
        
        // Add Employee menu item
        JMenuItem addEmployeeItem = new JMenuItem("ADD EMPLOYEE");
        addEmployeeItem.setFont(new Font("Tahoma", Font.PLAIN, 14));
        adminMenu.add(addEmployeeItem);
        
        addEmployeeItem.addActionListener(e -> {
            try {
                new AddEmployee().setVisible(true);
            } catch(Exception ex) {
                ex.printStackTrace();
            }
        });
        
        // Add Rooms menu item
        JMenuItem addRoomsItem = new JMenuItem("ADD ROOMS");
        addRoomsItem.setFont(new Font("Tahoma", Font.PLAIN, 14));
        adminMenu.add(addRoomsItem);
        
        addRoomsItem.addActionListener(e -> {
            try {
                new AddRooms().setVisible(true);
            } catch(Exception ex) {
                ex.printStackTrace();
            }
        });
        
        // Add Drivers menu item
        JMenuItem addDriversItem = new JMenuItem("ADD DRIVERS");
        addDriversItem.setFont(new Font("Tahoma", Font.PLAIN, 14));
        adminMenu.add(addDriversItem);
        
        addDriversItem.addActionListener(e -> {
            try {
                new AddDriver().setVisible(true);
            } catch(Exception ex) {
                ex.printStackTrace();
            }
        });
        
        // Handle window resize events
        addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                int width = getWidth();
                int height = getHeight();
                
                // Update background image size
                Image resizedImg = backgroundIcon.getImage().getScaledInstance(width, height, Image.SCALE_DEFAULT);
                backgroundLabel.setIcon(new ImageIcon(resizedImg));
                backgroundLabel.setBounds(0, 0, width, height);
                
                // Update welcome label position and size
                int newFontSize = Math.min(46, width/25);
                welcomeLabel.setFont(new Font("Tahoma", Font.BOLD, newFontSize));
                welcomeLabel.setBounds(width/19, height/15, width/2, 85);
            }
        });
        
        // Set frame to maximize by default
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setSize(screenWidth, screenHeight);
        setVisible(true);
        getContentPane().setBackground(Color.WHITE);
    }
}