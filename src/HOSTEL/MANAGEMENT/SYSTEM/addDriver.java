package HOSTEL.MANAGEMENT.SYSTEM;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class addDriver extends JFrame implements ActionListener {

    JTextField t2, t3, t5, t6, t8;
    JComboBox t4, t7;
    JButton y1, y2;

    addDriver() {
        // Gradient background panel
        JPanel gradientPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(26, 104, 110), getWidth(), getHeight(), new Color(0, 0, 0));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        gradientPanel.setBounds(0, 0, 1950, 1090);
        gradientPanel.setLayout(null);
        add(gradientPanel);

        // Main panel
        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 800, 490);
        panel.setBackground(new Color(26, 104, 110, 180));
        panel.setBorder(new LineBorder(Color.YELLOW, 2));
        panel.setLayout(null);
        gradientPanel.add(panel);

        JLabel l9 = createLabel("ADD Driver", 90, 15, 500, 40, 31);
        panel.add(l9);

        panel.add(createLabel("NAME", 90, 70));
        t2 = createTextField(200, 70); panel.add(t2);

        panel.add(createLabel("AGE", 90, 110));
        t3 = createTextField(200, 110); panel.add(t3);

        panel.add(createLabel("GENDER", 90, 150));
        t4 = createComboBox(new String[]{"MALE", "FEMALE"}, 200, 150); panel.add(t4);

        panel.add(createLabel("CAR COMPANY", 90, 190));
        t5 = createTextField(200, 190); panel.add(t5);

        panel.add(createLabel("CAR NAME", 90, 230));
        t6 = createTextField(200, 230); panel.add(t6);

        panel.add(createLabel("AVAILABLE", 90, 270));
        t7 = createComboBox(new String[]{"yes", "NO"}, 200, 270); panel.add(t7);

        panel.add(createLabel("LOCATION", 90, 310));
        t8 = createTextField(200, 310); panel.add(t8);

        y1 = createButton("Add", 64, 350); y1.addActionListener(this); panel.add(y1);
        y2 = createButton("Back", 200, 350); y2.addActionListener(this); panel.add(y2);

        // Image section
        ImageIcon l12 = new ImageIcon(ClassLoader.getSystemResource("icon/license.png"));
        Image l11 = l12.getImage().getScaledInstance(350, 300, Image.SCALE_DEFAULT);
        JLabel label = new JLabel(new ImageIcon(l11));
        label.setBounds(450, 60, 350, 300);
        panel.add(label);

        setUndecorated(true);
        setLocation(510, 120);
        setLayout(null);
        setSize(800, 490);
        setVisible(true);
    }

    private JLabel createLabel(String text, int x, int y) {
        return createLabel(text, x, y, 160, 22, 14);
    }

    private JLabel createLabel(String text, int x, int y, int w, int h, int size) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, w, h);
        label.setFont(new Font("Tahoma", Font.BOLD, size));
        label.setForeground(Color.WHITE);
        return label;
    }

    private JTextField createTextField(int x, int y) {
        JTextField field = new JTextField();
        field.setBounds(x, y, 160, 22);
        field.setFont(new Font("Tahoma", Font.PLAIN, 14));
        field.setForeground(Color.WHITE);
        field.setBackground(new Color(40, 40, 40));
        field.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        return field;
    }

    private JComboBox createComboBox(String[] items, int x, int y) {
        JComboBox combo = new JComboBox(items);
        combo.setBounds(x, y, 160, 22);
        combo.setFont(new Font("Tahoma", Font.PLAIN, 14));
        combo.setForeground(Color.WHITE);
        combo.setBackground(new Color(40, 40, 40));
        combo.setFocusable(false);
        return combo;
    }

    private JButton createButton(String text, int x, int y) {
        JButton button = new JButton(text);
        button.setBounds(x, y, 110, 40);
        button.setFont(new Font("Serif", Font.BOLD, 16));
        button.setBackground(new Color(0, 0, 0));
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        button.setFocusPainted(false);
        return button;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == y1) {
            try {
                String name = t2.getText();
                String age = t3.getText();
                String gender = (String) t4.getSelectedItem();
                String company = t5.getText();
                String carname = t6.getText();
                String available = (String) t7.getSelectedItem();
                String location = t8.getText();

                conection c = new conection();
                String q = "insert into driver values('" + name + "','" + age + "','" + gender + "','" + company + "','" + carname + "','" + available + "','" + location + "')";
                c.statement.executeUpdate(q);

                JOptionPane.showMessageDialog(null, "Driver Successfully Added");
                setVisible(false);
                new addDriver();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == y2) {
            new Admin();
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new addDriver();
    }
}
