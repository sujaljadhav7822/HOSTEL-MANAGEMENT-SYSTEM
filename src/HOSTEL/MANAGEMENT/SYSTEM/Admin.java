package HOSTEL.MANAGEMENT.SYSTEM;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Admin extends JFrame implements ActionListener {

    JButton add_Employee, add_Room, add_Drivers, logout, back;

    Admin() {

        // Set title and window properties
        setTitle("Admin Panel");
        setUndecorated(true);
        setLayout(null);
        setSize(1950, 1090);
        setVisible(true);

        // Gradient Background Panel
        JPanel gradientPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(26, 104, 110), getWidth(), getHeight(), new Color(0, 0, 0));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        gradientPanel.setLayout(null);
        gradientPanel.setBounds(0, 0, 1950, 1090);
        setContentPane(gradientPanel);

        // Add buttons with updated styles
        add_Employee = createButton("ADD EMPLOYEE", 250, 120);
        add_Room = createButton("ADD ROOM", 250, 280);
        add_Drivers = createButton("ADD DRIVERS", 250, 430);
        logout = createButton("Logout", 10, 650);
        back = createButton("Back", 110, 650);

        // Add icons with larger size
        addIconLabel("icon/employees.png", 70, 80);
        addIconLabel("icon/room.png", 70, 240);
        addIconLabel("icon/driver.png", 70, 400);

        // Add a decorative gif or image in the background

    }

    // Function to create buttons with updated styles
    private JButton createButton(String text, int x, int y) {
        JButton button = new JButton(text);
        button.setBounds(x, y, 200, 40);
        button.setFont(new Font("Serif", Font.BOLD, 16));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(0, 102, 204));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        button.setOpaque(true);
        button.addActionListener(this);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Hover effect with updated matching colors
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(0, 85, 170)); // Darker blue on hover
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(0, 102, 204)); // Original blue
            }
        });

        add(button);
        return button;
    }

    // Function to add icons with resizing
    private void addIconLabel(String iconPath, int x, int y) {
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource(iconPath));
        Image img = icon.getImage().getScaledInstance(150, 150, Image.SCALE_DEFAULT);
        JLabel label = new JLabel(new ImageIcon(img));
        label.setBounds(x, y, 150, 150);
        add(label);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == add_Employee) {
            new AddEmployee();


        } else if (e.getSource() == add_Room) {
            new AddRoom();



        } else if (e.getSource() == add_Drivers) {
            new addDriver();



        } else if (e.getSource() == logout) {
            System.exit(102);

        } else if (e.getSource() == back) {
            new Dashboard();
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Admin();
    }
}