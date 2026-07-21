package HOSTEL.MANAGEMENT.SYSTEM;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Dashboard extends JFrame implements ActionListener {

    JButton add, rec, std;

    Dashboard() {
        super("Hostel Management System");


        JLabel l9 = new JLabel("Hostel Managment System");
        l9.setBounds(230,50,1200,150);
        l9.setFont(new Font("Tahoma",Font.BOLD,70));
        l9.setForeground(Color.WHITE);
        add(l9);

        rec = new JButton("Hostel Office");
        rec.setBounds(600, 510, 170, 40);
        rec.setFont(new Font("Tahoma", Font.BOLD, 15));
        rec.setBackground(new Color(255, 98, 0));
        rec.setForeground(Color.WHITE);
        rec.setFocusPainted(false);
        rec.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2, true));
        rec.addActionListener(this);
        add(rec);

        add = new JButton("Admin");
        add.setBounds(890, 510, 170, 40);
        add.setFont(new Font("Tahoma", Font.BOLD, 15));
        add.setBackground(new Color(255, 98, 0));
        add.setForeground(Color.WHITE);
        add.setFocusPainted(false);
        add.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2, true));
        add.addActionListener(this);
        add(add);

        std = new JButton("Student");
        std.setBounds(310, 510, 170, 40);
        std.setFont(new Font("Tahoma", Font.BOLD, 15));
        std.setBackground(new Color(255, 98, 0));
        std.setForeground(Color.WHITE);
        std.setFocusPainted(false);
        std.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2, true));
        std.addActionListener(this);
        add(std);

        ImageIcon i111 = new ImageIcon(ClassLoader.getSystemResource("icon/addemp.png"));
        Image i22 = i111.getImage().getScaledInstance(200, 195, Image.SCALE_DEFAULT);
        ImageIcon imageIcon111 = new ImageIcon(i22);
        JLabel label11 = new JLabel(imageIcon111);
        label11.setBounds(295, 300, 200, 195);
        add(label11);

        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icon/boss.png"));
        Image i2 = i11.getImage().getScaledInstance(200, 195, Image.SCALE_DEFAULT);
        ImageIcon imageIcon11 = new ImageIcon(i2);
        JLabel label1 = new JLabel(imageIcon11);
        label1.setBounds(870, 300, 200, 195);
        add(label1);

        ImageIcon i222 = new ImageIcon(ClassLoader.getSystemResource("icon/Reception.png"));
        Image i88 = i222.getImage().getScaledInstance(200, 195, Image.SCALE_DEFAULT);
        ImageIcon imageIcon888 = new ImageIcon(i88);
        JLabel label55 = new JLabel(imageIcon888);
        label55.setBounds(585, 300, 200, 195);
        add(label55);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/Dashboard.gif"));
        Image i1 = imageIcon.getImage().getScaledInstance(1360, 700, Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(i1);
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(0, 0, 1360, 700);
        add(label);

        setLayout(null);
        setSize(1950, 1090);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == rec) {
            new Login();

        } else if (e.getSource() == add) {
            new Login2();

        } else if (e.getSource() == std) {
            new Login3();

        }
    }

    public static void main(String[] args) {
        new Dashboard();
    }
}
