package HOSTEL.MANAGEMENT.SYSTEM;
import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddEmployee extends JFrame implements ActionListener {

    JTextField tname, tage, tsalary, tphone, taadhar, temail;
    JRadioButton radioButtonM, radioButtonF;
    JComboBox tjob;
    JButton b1, b2;

    AddEmployee() {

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
        panel.setBorder(new LineBorder(Color.YELLOW, 4));
        add(panel);

        JLabel l1 = new JLabel("NAME");
        l1.setBounds(90, 70, 160, 22);
        l1.setFont(new Font("Tahoma", Font.BOLD, 14));
        l1.setForeground(Color.WHITE);
        panel.add(l1);

        tname = new JTextField();
        tname.setBounds(200, 70, 160, 22);
        tname.setFont(new Font("Tahoma", Font.PLAIN, 14));
        tname.setForeground(Color.WHITE);
        tname.setBackground(new Color(40, 40, 40));
        tname.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panel.add(tname);

        JLabel l3 = new JLabel("AGE");
        l3.setBounds(90, 110, 152, 22);
        l3.setFont(new Font("Tahoma", Font.BOLD, 14));
        l3.setForeground(Color.WHITE);
        panel.add(l3);

        tage = new JTextField();
        tage.setBounds(200, 110, 160, 22);
        tage.setFont(new Font("Tahoma", Font.PLAIN, 14));
        tage.setForeground(Color.WHITE);
        tage.setBackground(new Color(40, 40, 40));
        tage.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panel.add(tage);

        JLabel l4 = new JLabel("Gender");
        l4.setBounds(90, 150, 160, 22);
        l4.setFont(new Font("Tahoma", Font.BOLD, 14));
        l4.setForeground(Color.WHITE);
        panel.add(l4);

        radioButtonM = new JRadioButton("MALE");
        radioButtonM.setBounds(200, 150, 70, 27);
        radioButtonM.setOpaque(false);  // Transparent background
        radioButtonM.setFont(new Font("Tahoma", Font.BOLD, 14));
        radioButtonM.setForeground(Color.WHITE);
        panel.add(radioButtonM);

        radioButtonF = new JRadioButton("FEMALE");
        radioButtonF.setBounds(295, 150, 100, 27);
        radioButtonF.setOpaque(false);  // Transparent background
        radioButtonF.setFont(new Font("Tahoma", Font.BOLD, 14));
        radioButtonF.setForeground(Color.WHITE);
        panel.add(radioButtonF);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(radioButtonM);
        genderGroup.add(radioButtonF);

        JLabel job = new JLabel("job");
        job.setBounds(90, 190, 160, 22);
        job.setFont(new Font("Tahoma", Font.BOLD, 14));
        job.setForeground(Color.WHITE);
        panel.add(job);

        tjob = new JComboBox(new String[]{"Front Desk", "Housekeeping", "kitchen staff", "Room Service", "Manager", "Accountant", "chef"});
        tjob.setBounds(200, 190, 160, 22);
        tjob.setFont(new Font("Tahoma", Font.PLAIN, 14));
        tjob.setForeground(Color.WHITE);
        tjob.setBackground(new Color(40, 40, 40));
        panel.add(tjob);

        JLabel l5 = new JLabel("SALARY");
        l5.setBounds(90, 230, 160, 22);
        l5.setFont(new Font("Tahoma", Font.BOLD, 14));
        l5.setForeground(Color.WHITE);
        panel.add(l5);

        tsalary = new JTextField();
        tsalary.setBounds(200, 230, 160, 22);
        tsalary.setFont(new Font("Tahoma", Font.PLAIN, 14));
        tsalary.setForeground(Color.WHITE);
        tsalary.setBackground(new Color(40, 40, 40));
        tsalary.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panel.add(tsalary);

        JLabel l6 = new JLabel("PHONE");
        l6.setBounds(90, 270, 160, 22);
        l6.setFont(new Font("Tahoma", Font.BOLD, 14));
        l6.setForeground(Color.WHITE);
        panel.add(l6);

        tphone = new JTextField();
        tphone.setBounds(200, 270, 160, 22);
        tphone.setFont(new Font("Tahoma", Font.PLAIN, 14));
        tphone.setForeground(Color.WHITE);
        tphone.setBackground(new Color(40, 40, 40));
        tphone.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panel.add(tphone);

        JLabel l7 = new JLabel("ADHAR");
        l7.setBounds(90, 310, 160, 22);
        l7.setFont(new Font("Tahoma", Font.BOLD, 14));
        l7.setForeground(Color.WHITE);
        panel.add(l7);

        taadhar = new JTextField();
        taadhar.setBounds(200, 310, 160, 22);
        taadhar.setFont(new Font("Tahoma", Font.PLAIN, 14));
        taadhar.setForeground(Color.WHITE);
        taadhar.setBackground(new Color(40, 40, 40));
        taadhar.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panel.add(taadhar);

        JLabel l8 = new JLabel("EMAIL");
        l8.setBounds(90, 350, 160, 22);
        l8.setFont(new Font("Tahoma", Font.BOLD, 14));
        l8.setForeground(Color.WHITE);
        panel.add(l8);

        temail = new JTextField();
        temail.setBounds(200, 350, 160, 22);
        temail.setFont(new Font("Tahoma", Font.PLAIN, 14));
        temail.setForeground(Color.WHITE);
        temail.setBackground(new Color(40, 40, 40));
        temail.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panel.add(temail);

        JLabel l9 = new JLabel("ADD EMPLOYEE DETAILS");
        l9.setBounds(90, 15, 500, 22);
        l9.setFont(new Font("Tahoma", Font.BOLD, 31));
        l9.setForeground(Color.WHITE);
        panel.add(l9);

        b1 = new JButton("Add");
        b1.setBounds(64, 390, 110, 40);
        b1.setFont(new Font("Serif", Font.BOLD, 16));
        b1.setBackground(new Color(0, 153, 204));
        b1.setForeground(Color.WHITE);
        b1.setFocusPainted(false);
        b1.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        b1.addActionListener(this);
        panel.add(b1);

        b2 = new JButton("Back");
        b2.setBounds(200, 390, 110, 40);
        b2.setFont(new Font("Serif", Font.BOLD, 16));
        b2.setBackground(new Color(255, 51, 51));
        b2.setForeground(Color.WHITE);
        b2.setFocusPainted(false);
        b2.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        b2.addActionListener(this);
        panel.add(b2);

        setUndecorated(true);
        setLocation(510, 120);
        setLayout(null);
        setSize(800, 490);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            try {
                conection c = new conection();
                String name = tname.getText();
                String age = tage.getText();
                String salary = tsalary.getText();
                String phone = tphone.getText();
                String adhar = taadhar.getText();
                String email = temail.getText();
                String job = (String) tjob.getSelectedItem();
                String gender = null;
                if (radioButtonM.isSelected()) {
                    gender = "Male";
                } else if (radioButtonF.isSelected()) {
                    gender = "Female";
                }

                String q = "insert into employee values('" + name + "','" + age + "','" + gender + "','" + job + "','" + salary + "','" + phone + "','" + adhar + "','" + email + "')";
                c.statement.executeUpdate(q);

                JOptionPane.showMessageDialog(null, "Employee Successfully Added");
                setVisible(false);
                new AddEmployee();
                setVisible(false);

            } catch (Exception E) {
                E.printStackTrace();
            }
        } else if (e.getSource() == b2) {
            new Admin();
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new AddEmployee();
    }
}
