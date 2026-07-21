package HOSTEL.MANAGEMENT.SYSTEM;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JTextField textField1;
    JPasswordField passwordField1;
    JButton b1, b2;

    Login() {
        setTitle("Hostel Office Login");
        setLayout(null);
        setSize(500, 300);
        setLocation(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Background Panel with Gradient Effect
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(26, 104, 110), getWidth(), getHeight(), new Color(0, 0, 0));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panel.setLayout(null);
        panel.setBounds(0, 0, 600, 350);
        add(panel);

        JLabel label3 = new JLabel("Hostel Office Login");
        label3.setBounds(160, 4, 200, 45);
        label3.setFont(new Font("Tahoma", Font.BOLD, 20));
        label3.setForeground(Color.WHITE);
        panel.add(label3);

        JLabel label1 = new JLabel("Username");
        label1.setBounds(40, 60, 100, 30);
        label1.setFont(new Font("Tahoma", Font.BOLD, 16));
        label1.setForeground(Color.WHITE);
        panel.add(label1);

        JLabel label2 = new JLabel("Password");
        label2.setBounds(40, 110, 100, 30);
        label2.setFont(new Font("Tahoma", Font.BOLD, 16));
        label2.setForeground(Color.WHITE);
        panel.add(label2);

        textField1 = new JTextField();
        textField1.setBounds(150, 60, 200, 30);
        textField1.setForeground(Color.WHITE);
        textField1.setFont(new Font("Tahoma", Font.PLAIN, 15));
        textField1.setBackground(new Color(40, 40, 40));
        textField1.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panel.add(textField1);

        passwordField1 = new JPasswordField();
        passwordField1.setBounds(150, 110, 200, 30);
        passwordField1.setForeground(Color.WHITE);
        passwordField1.setBackground(new Color(40, 40, 40));
        passwordField1.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panel.add(passwordField1);

        b1 = new JButton("Login");
        b1.setBounds(40, 170, 150, 40);
        b1.setFont(new Font("Serif", Font.BOLD, 16));
        b1.setBackground(new Color(0, 153, 204));
        b1.setForeground(Color.WHITE);
        b1.setFocusPainted(false);
        b1.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        b1.addActionListener(this);
        panel.add(b1);

        b2 = new JButton("Cancel");
        b2.setBounds(200, 170, 150, 40);
        b2.setFont(new Font("Serif", Font.BOLD, 16));
        b2.setBackground(new Color(255, 51, 51));
        b2.setForeground(Color.WHITE);
        b2.setFocusPainted(false);
        b2.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        b2.addActionListener(this);
        panel.add(b2);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            try {
                conection c = new conection();
                String user = textField1.getText();
                String pass = new String(passwordField1.getPassword());
                String q = "SELECT * FROM login WHERE username = '" + user + "' AND password = '" + pass + "'";
                ResultSet resultSet = c.statement.executeQuery(q);
                if (resultSet.next()) {
                    new Hostel0ffice();

                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Username or Password", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == b2) {
            new Dashboard();

        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
