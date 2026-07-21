package HOSTEL.MANAGEMENT.SYSTEM;


import net.proteanit.sql.DbUtils;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class NewCustomer extends JFrame implements ActionListener {

    JButton b1,b2;
    JComboBox comboBox;
    JTextField textFieldNumber,textFieldName,textFieldState,textDeposite;
    JRadioButton r1,r2;
    Choice c1;
    JLabel date;
    NewCustomer(){
        JPanel panel = new JPanel();
        panel.setBounds(0,0,800,490);
        panel.setBackground(new Color(26,104,110));
        panel.setBorder(new LineBorder(Color.yellow,2));
        panel.setLayout(null);
        add(panel);

        setUndecorated(false);
        setLocation(510,120);
        setSize(800,490);
        getContentPane().setBackground(Color.black);
        setLayout(null);
        setVisible(true);







        JLabel l9 = new JLabel("New Customer Update");
        l9.setBounds(90,15,500,22);
        l9.setFont(new Font("Tahoma",Font.BOLD,31));
        l9.setForeground(Color.WHITE);
        panel.add(l9);

        JLabel labelID = new JLabel("ID");
        labelID.setBounds(35,76,200,14);
        labelID.setFont(new Font("Tahoma",Font.BOLD,17));
        labelID.setForeground(Color.WHITE);
        panel.add(labelID);

        comboBox = new JComboBox(new String[] {"Passport","Aadhar Card","Voter Id","Driving License"});
        comboBox.setBounds(150,76,160,20);
        comboBox.setFont(new Font("Tahoma",Font.PLAIN,16));
        comboBox.setForeground(Color.WHITE);
        comboBox.setBackground(Color.BLACK);
        panel.add( comboBox);

        JLabel labelNumber = new JLabel("Number");
        labelNumber.setBounds(35,105,200,14);
        labelNumber.setFont(new Font("Tahoma",Font.BOLD,17));
        labelNumber.setForeground(Color.WHITE);
        panel.add(labelNumber);

        textFieldNumber= new JTextField();
        textFieldNumber.setBounds(150,105,160,22);
        textFieldNumber.setFont(new Font("Tahoma",Font.PLAIN,14));
        textFieldNumber.setForeground(Color.WHITE);
        textFieldNumber.setBackground(Color.BLACK);
        panel.add( textFieldNumber);

        JLabel labelName = new JLabel("Name");
        labelName.setBounds(35,135,200,14);
        labelName.setFont(new Font("Tahoma",Font.BOLD,17));
        labelName.setForeground(Color.WHITE);
        panel.add(labelName);

        textFieldName= new JTextField();
        textFieldName.setBounds(150,135,160,22);
        textFieldName.setFont(new Font("Tahoma",Font.PLAIN,14));
        textFieldName.setForeground(Color.WHITE);
        textFieldName.setBackground(Color.BLACK);
        panel.add(textFieldName);

        JLabel labelGender= new JLabel("Gender");
        labelGender.setBounds(35,165,200,14);
        labelGender.setFont(new Font("Tahoma",Font.BOLD,17));
        labelGender.setForeground(Color.WHITE);
        panel.add(labelGender);

        r1= new JRadioButton("MALE");
        r1.setBounds(150,165,70,27);
        r1.setBackground(Color.BLACK);
        r1.setFont(new Font("Tahoma",Font.BOLD,14));
        r1.setForeground(Color.WHITE);
        panel.add( r1);

        r2= new JRadioButton("FEMALE");
        r2.setBounds(240,165,100,27);
        r2.setBackground(Color.BLACK);
        r2.setFont(new Font("Tahoma",Font.BOLD,14));
        r2.setForeground(Color.WHITE);
        panel.add( r2);

        JLabel labelState = new JLabel("State");
        labelState.setBounds(35,195,200,14);
        labelState.setFont(new Font("Tahoma",Font.BOLD,17));
        labelState.setForeground(Color.WHITE);
        panel.add(labelState);

        textFieldState = new JTextField();
        textFieldState.setBounds(150,195,160,22);
        textFieldState.setFont(new Font("Tahoma",Font.PLAIN,14));
        textFieldState.setForeground(Color.WHITE);
        textFieldState.setBackground(Color.BLACK);
        panel.add( textFieldState);

        JLabel labelRoom= new JLabel("Allocated Room Number");
        labelRoom.setBounds(35,225,230,14);
        labelRoom.setFont(new Font("Tahoma",Font.BOLD,17));
        labelRoom.setForeground(Color.WHITE);
        panel.add(labelRoom);

        c1 = new Choice();
        try{
            conection c = new conection();
            ResultSet resultSet =c.statement.executeQuery("select * from room");
            while (resultSet.next()){
                c1.add(resultSet.getString("roomnumber"));

            }


        }catch (Exception e){

            e.printStackTrace();

        }
        c1.setBounds(280,225,200,20);
        c1.setFont(new Font("Tahoma",Font.BOLD,14));
        c1.setForeground(Color.WHITE);
        c1.setBackground(Color.BLACK);
        panel.add(c1);

        JLabel labelCIS= new JLabel("Checked-In :");
        labelCIS.setBounds(35,255,230,14);
        labelCIS.setFont(new Font("Tahoma",Font.BOLD,17));
        labelCIS.setForeground(Color.WHITE);
        panel.add(labelCIS);

        Date date1 = new Date();

        date = new JLabel(""+date1);
        date.setBounds(280,255,260,14);
        date.setFont(new Font("Tahoma",Font.BOLD,17));
        date.setForeground(Color.WHITE);
        panel.add(date);

        JLabel labelDeposite = new JLabel("Deposite");
        labelDeposite.setBounds(35,285,200,17);
        labelDeposite.setFont(new Font("Tahoma",Font.BOLD,17));
        labelDeposite.setForeground(Color.WHITE);
        panel.add(labelDeposite);

        textDeposite = new JTextField();
        textDeposite.setBounds(280,285,160,22);
        textDeposite.setFont(new Font("Tahoma",Font.PLAIN,14));
        textDeposite.setForeground(Color.WHITE);
        textDeposite.setBackground(Color.BLACK);
        panel.add(textDeposite);

        b1 = new JButton("Add");
        b1.setBounds(64,390,110,40);
        b1.setBackground(new Color(0, 153, 204));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        panel.add(b1);

        b2 = new JButton("Back");
        b2.setBounds(200,390,110,40);
        b2.setBackground(new Color(255, 51, 51));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        panel.add(b2);










    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource()==b1){


            try {
                conection c = new conection();
                String radioBTn = null;
                if (r1.isSelected()){
                    radioBTn="Male";
                } else if (r2.isSelected()) {
                    radioBTn="Female";
                }

                String s1 = (String)comboBox.getSelectedItem();
                String s2 = textFieldNumber.getText();
                String s3 = textFieldName.getText();
                String s4 = radioBTn;
                String s5 = textFieldState.getText();
                String roomnumber = c1.getSelectedItem();
                String s7 = date.getText();
                String s8 = textDeposite.getText();



                String q = "insert into customer values('"+s1+"','"+s2+"','"+s3+"','"+s4+"','"+s5+"','"+roomnumber+"','"+s7+"','"+s8+"')";
                String q1="update room set availability = 'Occupied' where roomnumber = +roomnumber";
                c.statement.executeUpdate(q);
                c.statement.executeUpdate(q1);

                JOptionPane.showMessageDialog(null,"Added Successfully");
                 setVisible(false);

            }catch (Exception E){
                JOptionPane.showMessageDialog(null,"Error:"+ E.getMessage());
                E.printStackTrace();

            }
        } else if (e.getSource()==b2) {
            new Student();
            setVisible(false);

        }else {
            setVisible(false);
        }


    }

    public static void main(String[] args) {
        new NewCustomer();
    }
}

