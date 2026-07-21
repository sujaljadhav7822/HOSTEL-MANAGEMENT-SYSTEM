package HOSTEL.MANAGEMENT.SYSTEM;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Student extends JFrame {
    JButton notepad, calculator;

    Student() {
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

        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icon/login.gif"));
        Image i2 = i11.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon imageIcon11 = new ImageIcon(i2);
        JLabel label1 = new JLabel(imageIcon11);
        label1.setBounds(5, 450, 250, 250);
        panel1.add(label1);



        JButton btnNSF = new JButton("New Student Form");
        btnNSF.setBounds(30, 30, 200, 30);
        btnNSF.setBackground(new Color(0, 153, 204));
        btnNSF.setForeground(Color.WHITE);
        btnNSF.setFocusPainted(false);
        btnNSF.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        panel1.add(btnNSF);
        btnNSF.addActionListener(e -> {
            new NewCustomer();

        });

        JButton btnRoom = new JButton("Manager Info");
        btnRoom.setBounds(30, 70, 200, 30);
        btnRoom.setBackground(new Color(0, 153, 204));
        btnRoom.setForeground(Color.WHITE);
        btnRoom.setFocusPainted(false);
        btnRoom.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        panel1.add(btnRoom);
        btnRoom.addActionListener(e -> {
            new ManagerInfo();

        });

        JButton btnDepartment = new JButton("Search Room");
        btnDepartment.setBounds(30, 110, 200, 30);
        btnDepartment.setBackground(new Color(0, 153, 204));
        btnDepartment.setForeground(Color.WHITE);
        btnDepartment.setFocusPainted(false);
        btnDepartment.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        panel1.add(btnDepartment);
        btnDepartment.addActionListener(e -> {
            new SearchRoom1();

        });

        JButton btnAE = new JButton("Payment");
        btnAE.setBounds(30, 150, 200, 30);
        btnAE.setBackground(new Color(0, 153, 204));
        btnAE.setForeground(Color.WHITE);
        btnAE.setFocusPainted(false);
        btnAE.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        panel1.add(btnAE);
        btnAE.addActionListener(e -> new Payment());

        JButton btnMI = new JButton("Complain");
        btnMI.setBounds(30, 190, 200, 30);
        btnMI.setBackground(new Color(0, 153, 204));
        btnMI.setForeground(Color.WHITE);
        btnMI.setFocusPainted(false);
        btnMI.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        panel1.add(btnMI);
        btnMI.addActionListener(e -> {
            new complain();

        });

        JButton calculator = new JButton("Calculator");
        calculator.setBounds(30, 230, 200, 30);
        calculator.setBackground(new Color(0, 153, 204));
        calculator.setForeground(Color.WHITE);
        calculator.setFocusPainted(false);
        calculator.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        panel1.add(calculator);
        calculator.addActionListener(e -> {
            try {
                Runtime.getRuntime().exec("calc.exe");
            } catch (Exception E) {
                E.printStackTrace();
            }
        });

        JButton notepad = new JButton("Notepad");
        notepad.setBounds(30, 270, 200, 30);
        notepad.setBackground(new Color(0, 153, 204));
        notepad.setForeground(Color.WHITE);
        notepad.setFocusPainted(false);
        notepad.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        panel1.add(notepad);
        notepad.addActionListener(e -> {
            try {
                Runtime.getRuntime().exec("notepad.exe");
            } catch (Exception E) {
                E.printStackTrace();
            }
        });

        JButton btnB = new JButton("Back");
        btnB.setBounds(150, 390, 100, 30);
        btnB.setBackground(Color.RED);
        btnB.setForeground(Color.WHITE);
        btnB.setFocusPainted(false);
        btnB.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        panel1.add(btnB);
        btnB.addActionListener(e -> {
            new Dashboard();
            setVisible(false);
        });

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(1950, 1090);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Student().setVisible(true);
    }
}
