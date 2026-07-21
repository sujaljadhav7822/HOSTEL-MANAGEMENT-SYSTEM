package HOSTEL.MANAGEMENT.SYSTEM;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddRoom extends JFrame implements ActionListener {

    JTextField t2, t4;
    JComboBox<String> t3, t5, t6;
    JButton b1, b2, sh;

    AddRoom() {

        JPanel panel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(26, 104, 110), getWidth(), getHeight(), new Color(0, 0, 0));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panel.setBounds(0, 0, 800, 490);
        panel.setLayout(null);
        panel.setBorder(new LineBorder(Color.YELLOW, 2));
        add(panel);

        JLabel l1 = new JLabel("ADD ROOM");
        l1.setBounds(194, 10, 300, 22);
        l1.setFont(new Font("Tahoma", Font.BOLD, 22));
        l1.setForeground(Color.WHITE);
        panel.add(l1);

        JLabel l2 = new JLabel("Room Number");
        l2.setBounds(64, 70, 152, 22);
        l2.setFont(new Font("Tahoma", Font.BOLD, 14));
        l2.setForeground(Color.WHITE);
        panel.add(l2);

        t2 = new JTextField();
        t2.setBounds(200, 70, 152, 22);
        t2.setFont(new Font("Tahoma", Font.PLAIN, 14));
        t2.setForeground(Color.WHITE);
        t2.setBackground(new Color(40, 40, 40));
        t2.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panel.add(t2);

        JLabel l3 = new JLabel("Availability");
        l3.setBounds(64, 110, 152, 22);
        l3.setFont(new Font("Tahoma", Font.BOLD, 14));
        l3.setForeground(Color.WHITE);
        panel.add(l3);

        t3 = new JComboBox<>(new String[]{"Available", "Occupied"});
        t3.setBounds(200, 110, 152, 22);
        t3.setFont(new Font("Tahoma", Font.PLAIN, 14));
        t3.setForeground(Color.WHITE);
        t3.setBackground(new Color(40, 40, 40));
        panel.add(t3);

        JLabel l4 = new JLabel("Price");
        l4.setBounds(64, 150, 152, 22);
        l4.setFont(new Font("Tahoma", Font.BOLD, 14));
        l4.setForeground(Color.WHITE);
        panel.add(l4);

        t4 = new JTextField();
        t4.setBounds(200, 150, 152, 22);
        t4.setFont(new Font("Tahoma", Font.PLAIN, 14));
        t4.setForeground(Color.WHITE);
        t4.setBackground(new Color(40, 40, 40));
        t4.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panel.add(t4);

        JLabel l5 = new JLabel("Cleaning Status");
        l5.setBounds(64, 190, 152, 22);
        l5.setFont(new Font("Tahoma", Font.BOLD, 14));
        l5.setForeground(Color.WHITE);
        panel.add(l5);

        t5 = new JComboBox<>(new String[]{"Cleaned", "Dirty"});
        t5.setBounds(200, 190, 152, 22);
        t5.setFont(new Font("Tahoma", Font.PLAIN, 14));
        t5.setForeground(Color.WHITE);
        t5.setBackground(new Color(40, 40, 40));
        panel.add(t5);

        JLabel l6 = new JLabel("Bed Type");
        l6.setBounds(64, 230, 152, 22);
        l6.setFont(new Font("Tahoma", Font.BOLD, 14));
        l6.setForeground(Color.WHITE);
        panel.add(l6);

        t6 = new JComboBox<>(new String[]{"Single", "Double"});
        t6.setBounds(200, 230, 152, 22);
        t6.setFont(new Font("Tahoma", Font.PLAIN, 14));
        t6.setForeground(Color.WHITE);
        t6.setBackground(new Color(40, 40, 40));
        panel.add(t6);

        b1 = new JButton("Add");
        b1.setBounds(64, 300, 110, 40);
        b1.setFont(new Font("Serif", Font.BOLD, 16));
        b1.setBackground(new Color(0, 153, 204));
        b1.setForeground(Color.WHITE);
        b1.setFocusPainted(false);
        b1.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        b1.addActionListener(this);
        panel.add(b1);

        b2 = new JButton("Back");
        b2.setBounds(200, 300, 110, 40);
        b2.setFont(new Font("Serif", Font.BOLD, 16));
        b2.setBackground(new Color(255, 51, 51));
        b2.setForeground(Color.WHITE);
        b2.setFocusPainted(false);
        b2.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        b2.addActionListener(this);
        panel.add(b2);



        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/roomser.png"));
        Image image = icon.getImage().getScaledInstance(350, 300, Image.SCALE_DEFAULT);
        JLabel label = new JLabel(new ImageIcon(image));
        label.setBounds(450, 60, 350, 300);
        panel.add(label);

        setUndecorated(true);
        setLocation(510, 120);
        setLayout(null);
        setSize(800, 490);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == sh) {
            setVisible(false);
        } else if (e.getSource() == b1) {
            try {
                conection c = new conection();
                String roomnumber = t2.getText();
                String availability = (String) t3.getSelectedItem();
                String cleaning_status = (String) t5.getSelectedItem();
                String price = t4.getText();
                String bed_type = (String) t6.getSelectedItem();

                String q = "insert into room values('" + roomnumber + "','" + availability + "','" + cleaning_status + "','" + price + "','" + bed_type + "')";
                c.statement.executeUpdate(q);

                JOptionPane.showMessageDialog(null, "Room Successfully Added");
                this.setVisible(false);
                new AddRoom();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == b2) {
            new Admin();
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new AddRoom();
    }
}
