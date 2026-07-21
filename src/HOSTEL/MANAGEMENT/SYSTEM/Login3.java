package HOSTEL.MANAGEMENT.SYSTEM;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Login3 extends JFrame implements ActionListener {

    JTextField textField;
    JPasswordField passwordField;

    JButton b1,b2,b3;

    Login3(){
        JLabel label1 = new JLabel("Username");
        label1.setBounds(40,20,100,30);
        label1.setFont(new Font("Tahoma",Font.BOLD,16));
        label1.setForeground(new Color(255,255,255));
        add(label1);

        JLabel label2 = new JLabel("Password");
        label2.setBounds(40,70,100,30);
        label2.setFont(new Font("Tahoma",Font.BOLD,16));
        label2.setForeground(new Color(255,255,255));
        add(label2);
        textField = new JTextField();
        textField.setBounds(150,20,150,30);
        textField.setForeground(Color.WHITE);
        textField.setFont(new Font("Tahoma",Font.PLAIN,15));
        textField.setBackground(new Color(26,104,110));
        add(textField);

        passwordField = new JPasswordField();
        passwordField.setBounds(150,70,150,30);
        passwordField.setForeground(Color.WHITE);
        passwordField.setBackground(new Color(26,104,110));
        add(passwordField);



        b1 = new JButton("Login");
        b1.setBounds(40,140,120,30);
        b1.setFont(new Font("serif",Font.BOLD,15));
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        add(b1);

        b2 = new JButton("SignUp");
        b2.setBounds(180,140,120,30);
        b2.setFont(new Font("serif",Font.BOLD,15));
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        add(b2);

        b3 = new JButton("Forget Password");
        b3.setBounds(90,180,170,30);
        b3.setFont(new Font("serif",Font.BOLD,15));
        b3.setBackground(Color.BLACK);
        b3.setForeground(Color.WHITE);
        b3.addActionListener(this);
        add(b3);






        getContentPane().setBackground(new Color(0,0,0));
        setLayout(null);
        setLocation(400,270);
        setSize(600,300);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()== b1){
            Boolean status = false;
            try {
                conection c = new conection();
                String sql = "select * from account where username=? and password=?";
                PreparedStatement st = c.connection.prepareStatement(sql);

                st.setString(1, textField.getText());
                st.setString(2, passwordField.getText());

                ResultSet rs = st.executeQuery();
                if (rs.next()) {
                    setVisible(false);
                   new Student();
                } else
                    JOptionPane.showMessageDialog(null, "Invalid Login or Password!");

            } catch (Exception e2) {
                e2.printStackTrace();
            }

        }
        if(e.getSource() == b2){
             new Signup();
             setVisible(false);
        }
        if(e.getSource() == b3){
            new ForgetPassword();
            setVisible(false);
        }

    }

    public static void main(String[] args) {
        new Login3();

    }









}
