package HOSTEL.MANAGEMENT.SYSTEM;

import net.proteanit.sql.DbUtils;
import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

class GradientPanel extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        GradientPaint gp = new GradientPaint(0, 0, new Color(26, 104, 110), getWidth(), getHeight(), new Color(0, 0, 0));
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, getWidth(), getHeight());
    }
}

public class complain extends JFrame implements ActionListener {
    JButton b1, b2;
    JComboBox<String> comboBox;
    JTextField textFieldNumber, textFieldName, textFieldcomplaincheck, textRoomno;
    JRadioButton r1, r2;
    Choice c1;
    JLabel date;

    complain() {
        JPanel panel = new GradientPanel();
        panel.setBounds(0, 0, 800, 490);
        panel.setBorder(new LineBorder(Color.YELLOW, 2));
        panel.setLayout(null);
        add(panel);

        setUndecorated(false);
        setLocation(510, 120);
        setSize(800, 490);
        getContentPane().setBackground(Color.BLACK);
        setLayout(null);
        setVisible(true);

        JLabel l9 = new JLabel("Student Complain Register");
        l9.setBounds(90, 15, 500, 30);
        l9.setFont(new Font("Tahoma", Font.BOLD, 31));
        l9.setForeground(Color.WHITE);
        panel.add(l9);

        JLabel labelNumber = new JLabel("Mobile Number");
        labelNumber.setBounds(35, 80, 200, 14);
        labelNumber.setFont(new Font("Tahoma", Font.BOLD, 17));
        labelNumber.setForeground(Color.WHITE);
        panel.add(labelNumber);

        textFieldNumber = new JTextField();
        textFieldNumber.setBounds(180, 80, 160, 22);
        textFieldNumber.setFont(new Font("Tahoma", Font.PLAIN, 14));
        textFieldNumber.setForeground(Color.WHITE);
        textFieldNumber.setBackground(Color.BLACK);
        panel.add(textFieldNumber);

        JLabel labelName = new JLabel("Name");
        labelName.setBounds(35, 120, 200, 14);
        labelName.setFont(new Font("Tahoma", Font.BOLD, 17));
        labelName.setForeground(Color.WHITE);
        panel.add(labelName);

        textFieldName = new JTextField();
        textFieldName.setBounds(180, 120, 160, 22);
        textFieldName.setFont(new Font("Tahoma", Font.PLAIN, 14));
        textFieldName.setForeground(Color.WHITE);
        textFieldName.setBackground(Color.BLACK);
        panel.add(textFieldName);

        JLabel labelGender = new JLabel("Gender");
        labelGender.setBounds(35, 160, 200, 14);
        labelGender.setFont(new Font("Tahoma", Font.BOLD, 17));
        labelGender.setForeground(Color.WHITE);
        panel.add(labelGender);

        r1 = new JRadioButton("MALE");
        r1.setBounds(150, 160, 70, 27);
        r1.setBackground(Color.BLACK);
        r1.setFont(new Font("Tahoma", Font.BOLD, 14));
        r1.setForeground(Color.WHITE);
        panel.add(r1);

        r2 = new JRadioButton("FEMALE");
        r2.setBounds(240, 160, 100, 27);
        r2.setBackground(Color.BLACK);
        r2.setFont(new Font("Tahoma", Font.BOLD, 14));
        r2.setForeground(Color.WHITE);
        panel.add(r2);

        JLabel labelState = new JLabel("Complain");
        labelState.setBounds(35, 200, 200, 14);
        labelState.setFont(new Font("Tahoma", Font.BOLD, 17));
        labelState.setForeground(Color.WHITE);
        panel.add(labelState);

        textFieldcomplaincheck = new JTextField();
        textFieldcomplaincheck.setBounds(150, 200, 400, 22);
        textFieldcomplaincheck.setFont(new Font("Tahoma", Font.PLAIN, 14));
        textFieldcomplaincheck.setForeground(Color.WHITE);
        textFieldcomplaincheck.setBackground(Color.BLACK);
        panel.add(textFieldcomplaincheck);

        JLabel labelCIS = new JLabel("Checked-In:");
        labelCIS.setBounds(35, 280, 230, 14);
        labelCIS.setFont(new Font("Tahoma", Font.BOLD, 17));
        labelCIS.setForeground(Color.WHITE);
        panel.add(labelCIS);

        Date date1 = new Date();
        date = new JLabel("" + date1);
        date.setBounds(280, 280, 260, 14);
        date.setFont(new Font("Tahoma", Font.BOLD, 17));
        date.setForeground(Color.WHITE);
        panel.add(date);

        JLabel labelDeposite = new JLabel("Room No");
        labelDeposite.setBounds(35, 240, 200, 17);
        labelDeposite.setFont(new Font("Tahoma", Font.BOLD, 17));
        labelDeposite.setForeground(Color.WHITE);
        panel.add(labelDeposite);

        textRoomno = new JTextField();
        textRoomno.setBounds(280, 240, 160, 22);
        textRoomno.setFont(new Font("Tahoma", Font.PLAIN, 14));
        textRoomno.setForeground(Color.WHITE);
        textRoomno.setBackground(Color.BLACK);
        panel.add(textRoomno);

        JLabel labelID = new JLabel("Complain Status");
        labelID.setBounds(35, 320, 200, 14);
        labelID.setFont(new Font("Tahoma", Font.BOLD, 17));
        labelID.setForeground(Color.WHITE);
        panel.add(labelID);

        comboBox = new JComboBox<>(new String[]{"Pending", "Completed"});
        comboBox.setBounds(280, 320, 160, 20);
        comboBox.setFont(new Font("Tahoma", Font.PLAIN, 16));
        comboBox.setForeground(Color.WHITE);
        comboBox.setBackground(Color.BLACK);
        panel.add(comboBox);

        b1 = new JButton("Add");
        b1.setBounds(64, 390, 110, 40);
        b1.setBackground(new Color(0, 153, 204));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        panel.add(b1);

        b2 = new JButton("Back");
        b2.setBounds(200, 390, 110, 40);
        b2.setBackground(new Color(255, 51, 51));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        panel.add(b2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            try {
                conection c = new conection();
                String radioBtn = null;
                if (r1.isSelected()) {
                    radioBtn = "Male";
                } else if (r2.isSelected()) {
                    radioBtn = "Female";
                }

                String s1 = textFieldNumber.getText();
                String s2 = textFieldName.getText();
                String s3 = radioBtn;
                String s4 = textFieldcomplaincheck.getText();
                String roomNo = textRoomno.getText();
                String s5 = date.getText();
                String s8 = (String) comboBox.getSelectedItem();

                String q = "INSERT INTO complain VALUES('" + s1 + "','" + s2 + "','" + s3 + "','" + s4 + "','" + roomNo + "','" + s5 + "','" + s8 + "')";
                c.statement.executeUpdate(q);

                JOptionPane.showMessageDialog(null, "Complain Registered Successfully");


            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                ex.printStackTrace();
            }
        } else if (e.getSource() == b2) {
            new Student();
            setVisible(false);
        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new complain();
    }
}
