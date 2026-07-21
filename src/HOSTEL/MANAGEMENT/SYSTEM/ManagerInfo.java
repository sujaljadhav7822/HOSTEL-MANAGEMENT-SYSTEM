package HOSTEL.MANAGEMENT.SYSTEM;

import net.proteanit.sql.DbUtils;
import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class ManagerInfo extends JFrame implements ActionListener {
    JTable table;
    JButton backButton;
    JScrollPane scrollPane;

    ManagerInfo() {
        setTitle("Manager Information");
        setSize(1200, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.BLACK);
        setLayout(null);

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
        panel.setBounds(0, 0, 1350, 600);
        panel.setBorder(new LineBorder(Color.YELLOW, 2));
        panel.setLayout(null);
        add(panel);

        String[] columnNames = {"NAME", "AGE", "GENDER", "JOB", "SALARY", "PHONE", "AADHAR", "EMAIL"};
        int x = 30;
        for (String column : columnNames) {
            JLabel label = new JLabel(column);
            label.setBounds(x, 20, 60, 22);
            label.setFont(new Font("Tahoma", Font.BOLD, 12));
            label.setForeground(Color.WHITE);
            panel.add(label);
            x += 150;
        }

        table = new JTable();
        table.setFont(new Font("Tahoma", Font.PLAIN, 15));
        table.setBackground(Color.BLACK);
        table.setForeground(Color.WHITE);

        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(10, 50, 1150, 400);
        scrollPane.getViewport().setBackground(Color.BLACK);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        panel.add(scrollPane);

        try {
            conection c = new conection();
            String query = "SELECT * FROM employee WHERE job = 'Manager'";
            ResultSet resultSet = c.statement.executeQuery(query);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e) {
            e.printStackTrace();
        }

        backButton = new JButton("Back");
        backButton.setBounds(60, 500, 110, 40);
        backButton.setBackground(new Color(207, 4, 35));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        backButton.setFont(new Font("Tahoma", Font.BOLD, 16));
        backButton.addActionListener(this);
        panel.add(backButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton) {
            new Student();
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new ManagerInfo();
    }
}