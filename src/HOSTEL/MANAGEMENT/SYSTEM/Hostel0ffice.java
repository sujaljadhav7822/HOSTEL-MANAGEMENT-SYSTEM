package HOSTEL.MANAGEMENT.SYSTEM;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Hostel0ffice extends JFrame {

    Hostel0ffice() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(26, 104, 110), getWidth(), getHeight(), new Color(0, 0, 0));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panel.setLayout(null);
        panel.setBounds(280, 5, 1238, 820);
        add(panel);

        JPanel panel1 = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(26, 104, 110), getWidth(), getHeight(), new Color(0, 0, 0));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panel1.setLayout(null);
        panel1.setBounds(5, 5, 270, 820);
        add(panel1);



        ImageIcon l12 = new ImageIcon(ClassLoader.getSystemResource("icon/name1.gif"));
        Image l11 = l12.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        JLabel label = new JLabel(new ImageIcon(l11));
        label.setBounds(5, 430, 250, 250);
        panel1.add(label);

        String[] buttonNames = {"Student Info", "All Employee Info", "Check Out", "Update Check-in Detail", "Update Complain", "Search Room", "Log Out", "Back"};
        ActionListener[] actions = {
                e -> new CustomerInfo(),
                e -> new Employee(),
                e -> new CheckOut(),
                e -> new UpdateCheck(),
                e -> new complainupdate(),
                e -> new SearchRoom(),
                e -> System.exit(102),
                e -> new Dashboard()
        };

        int yPos = 30;
        for (int i = 0; i < buttonNames.length; i++) {
            JButton button = new JButton(buttonNames[i]);
            button.setBounds(30, yPos, 200, 30);
            if (buttonNames[i].equals("Back")) {
                button.setBackground(Color.RED);
            } else {
                button.setBackground(new Color(0, 153, 204));
            }
            button.setForeground(Color.WHITE);
            button.setFocusPainted(false);
            button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
            button.addActionListener(actions[i]);
            panel1.add(button);
            yPos += 40;
        }

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(1950, 1090);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Hostel0ffice();
    }
}
