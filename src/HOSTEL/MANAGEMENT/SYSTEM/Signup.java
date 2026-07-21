package HOSTEL.MANAGEMENT.SYSTEM;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Signup extends JFrame implements ActionListener {
    JButton create,Back;

    JTextField tfname,tfusername,tfanswer,tfpassword;
    Choice security;

    Signup(){
        JLabel label1 = new JLabel("Username");
        label1.setBounds(40,20,100,30);
        label1.setFont(new Font("Tahoma",Font.BOLD,16));
        label1.setForeground(new Color(255,255,255));
        add(label1);


        tfusername = new JTextField();
        tfusername.setBounds(150,20,150,30);
        tfusername.setForeground(Color.WHITE);
        tfusername.setFont(new Font("Tahoma",Font.PLAIN,15));
        tfusername.setBackground(new Color(26,104,110));
        add(tfusername);


        JLabel label2 = new JLabel("Name");
        label2.setBounds(40,70,100,30);
        label2.setFont(new Font("Tahoma",Font.BOLD,16));
        label2.setForeground(new Color(255,255,255));
        add(label2);

        tfname = new JTextField();
        tfname.setBounds(150,70,150,30);
        tfname.setForeground(Color.WHITE);
        tfname.setFont(new Font("Tahoma",Font.PLAIN,15));
        tfname.setBackground(new Color(26,104,110));
        add(tfname);

        JLabel label3 = new JLabel("Password");
        label3.setBounds(40,120,100,30);
        label3.setFont(new Font("Tahoma",Font.BOLD,16));
        label3.setForeground(new Color(255,255,255));
        add(label3);

        tfpassword = new JPasswordField();
        tfpassword.setBounds(150,120,150,30);
        tfpassword.setForeground(Color.WHITE);
        tfpassword.setBackground(new Color(26,104,110));
        add(tfpassword);

        JLabel label4 = new JLabel("Security Question");
        label4.setBounds(40,170,100,30);
        label4.setFont(new Font("Tahoma",Font.BOLD,16));
        label4.setForeground(new Color(255,255,255));
        add(label4);

        security =new Choice();
        security.add("Fav Character from the Boys");
        security.add("Fav Marvel superhero");
        security.add("Your Lucky Number");
        security.add("Your fav Cricketer");
        security.setBounds(150,170,160,30);
        security.setBackground(new Color(26,104,110));
        add(security);

        JLabel label5 = new JLabel("Answer");
        label5.setBounds(40,220,100,30);
        label5.setFont(new Font("Tahoma",Font.BOLD,16));
        label5.setForeground(new Color(255,255,255));
        add(label5);

        tfanswer = new JTextField();
        tfanswer.setBounds(150,220,150,30);
        tfanswer.setForeground(Color.WHITE);
        tfanswer.setFont(new Font("Tahoma",Font.PLAIN,15));
        tfanswer.setBackground(new Color(26,104,110));
        add(tfanswer);



        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/login.gif"));
        Image I1 = imageIcon.getImage().getScaledInstance(255,200,Image.SCALE_DEFAULT);
        JLabel label = new JLabel(imageIcon);
        label.setBounds(315,20,255,200);
        add(label);

        create= new JButton("creatw");
        create.setBounds(40,400,120,30);
        create.setFont(new Font("serif",Font.BOLD,15));
        create.setBackground(Color.BLACK);
        create.setForeground(Color.WHITE);
        create.addActionListener(this);
        add(create);

        Back = new JButton("Back");
        Back.setBounds(180,400,120,30);
        Back.setFont(new Font("serif",Font.BOLD,15));
        Back.setBackground(Color.BLACK);
        Back.setForeground(Color.WHITE);
        Back.addActionListener(this);
        add(Back);








        getContentPane().setBackground(new Color(0,0,0));
        setLayout(null);
        setLocation(400,200);
        setSize(600,500);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()== create){
            String username=tfusername.getText();
            String name=tfname.getText();
            String password=tfpassword.getText();
            String question=security.getSelectedItem();
            String answer=tfanswer.getText();
            String query="insert into account values('"+username+"','"+name+"','"+password+"','"+question+"','"+answer+"')";
            try{
                conection c = new conection();
                c.statement.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Account Created Successfuly");
                setVisible(false);
                new Login().setVisible(true);
            }catch(Exception E){
                E.printStackTrace();
            }

        }
        if(e.getSource() == Back){
            new Login3();
            setVisible(false);
        }


    }

    public static void main(String[] args) {
        new Signup();

    }









}
