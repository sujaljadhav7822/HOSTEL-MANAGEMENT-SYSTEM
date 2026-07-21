package HOSTEL.MANAGEMENT.SYSTEM;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Employee extends JFrame implements ActionListener {

    JTable table;
    JButton b2;

    Employee() {
        setTitle("Employee Details");
        setLocation(110, 100);
        setSize(1200, 600);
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
        panel.setBounds(0, 0, 1200, 600);
        panel.setBorder(new LineBorder(Color.YELLOW, 2));
        panel.setLayout(null);
        add(panel);

        String[] columnNames = {"NAME", "AGE", "GENDER", "JOB", "SALARY", "PHONE", "ADHAR", "EMAIL"};
        int x = 50;
        for (String col : columnNames) {
            JLabel label = new JLabel(col);
            label.setBounds(x, 20, 120, 22);
            label.setFont(new Font("Tahoma", Font.BOLD, 7));
            label.setForeground(Color.WHITE);
            panel.add(label);
            x += 150;
        }

        table = new JTable();
        table.setFont(new Font("Tahoma", Font.PLAIN, 15));
        table.setBackground(Color.BLACK);
        table.setForeground(Color.WHITE);
        table.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(10, 50, 1150, 400);
        scrollPane.setBorder(new LineBorder(Color.YELLOW, 2));
        scrollPane.getVerticalScrollBar().setBackground(Color.DARK_GRAY);
        scrollPane.getHorizontalScrollBar().setBackground(Color.DARK_GRAY);
        panel.add(scrollPane);

        try {
            conection c = new conection();
            String EmployeeInfo = "SELECT * FROM employee";
            ResultSet resultSet = c.statement.executeQuery(EmployeeInfo);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e) {
            e.printStackTrace();
        }

        b2 = new JButton("Back");
        b2.setBounds(50, 500, 120, 40);
        b2.setBackground(Color.RED);
        b2.setForeground(Color.WHITE);
        b2.setFont(new Font("Tahoma", Font.BOLD, 16));
        b2.setFocusPainted(false);
        b2.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        b2.addActionListener(this);
        panel.add(b2);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b2) {
            new Hostel0ffice();
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Employee();
    }
}
