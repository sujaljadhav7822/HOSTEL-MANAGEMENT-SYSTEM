package HOSTEL.MANAGEMENT.SYSTEM;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class complainupdate extends JFrame {


    complainupdate(){
        JPanel panel = new JPanel();
        panel.setBounds(5,5,790,490);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        JLabel label = new JLabel("Update Complain");
        label.setBounds(100,20,400,30);
        label.setFont(new Font("Tahoma",Font.PLAIN,20));
        label.setForeground(Color.WHITE);
        panel.add(label);

        JLabel UserId = new JLabel("Room No");
        UserId.setBounds(30,80,150,30);
        UserId.setFont(new Font("Tahoma",Font.BOLD,14));
        UserId.setForeground(Color.WHITE);
        panel.add(UserId);

        Choice Roomno = new Choice();
        Roomno.setBounds(200,80,150,25);
        panel.add(Roomno);
        try {
            conection C = new conection();
            ResultSet resultSet = C.statement.executeQuery("select * from complain");
            while (resultSet.next()){
                Roomno.add(resultSet.getString("Roomno"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }


        JLabel MobileNumber = new JLabel("MobileNumber");
        MobileNumber.setBounds(30,130,150,30);
        MobileNumber.setFont(new Font("Tahoma",Font.BOLD,14));
        MobileNumber.setForeground(Color.WHITE);
        panel.add(MobileNumber);

        JLabel labelMobileNumber = new JLabel();
        labelMobileNumber .setBounds(200,130,150,30);
        labelMobileNumber .setFont(new Font("Tahoma",Font.BOLD,14));
        labelMobileNumber .setForeground(Color.WHITE);
        panel.add(labelMobileNumber );


        JLabel complainRe = new JLabel("Complain");
        complainRe.setBounds(30,180,150,30);
        complainRe.setFont(new Font("Tahoma",Font.BOLD,14));
        complainRe.setForeground(Color.WHITE);
        panel.add(complainRe);

        JLabel labelcomplainRe = new JLabel();
        labelcomplainRe.setBounds(200,180,400,30);
        labelcomplainRe.setFont(new Font("Tahoma",Font.BOLD,14));
        labelcomplainRe.setForeground(Color.WHITE);
        panel.add(labelcomplainRe);










        JLabel checkintime = new JLabel("Check-In Time");
        checkintime.setBounds(30,230,150,30);
        checkintime.setFont(new Font("Tahoma",Font.BOLD,14));
        checkintime.setForeground(Color.WHITE);
        panel.add(checkintime);

        JLabel labelcheckintime = new JLabel();
        labelcheckintime.setBounds(200,230,200,30);
        labelcheckintime.setFont(new Font("Tahoma",Font.BOLD,14));
        labelcheckintime.setForeground(Color.WHITE);
        panel.add(labelcheckintime);

        JLabel checkouttime = new JLabel("Check-Out Time");
        checkouttime.setBounds(30,280,150,30);
        checkouttime.setFont(new Font("Tahoma",Font.BOLD,14));
        checkouttime.setForeground(Color.WHITE);
        panel.add(checkouttime);

        Date date = new Date();

        JLabel labelcheckouttime = new JLabel(""+date);
        labelcheckouttime.setBounds(200,280,200,30);
        labelcheckouttime.setFont(new Font("Tahoma",Font.BOLD,14));
        labelcheckouttime.setForeground(Color.WHITE);
        panel.add(labelcheckouttime);


        JLabel label7  = new JLabel("Complain Status :");
        label7.setBounds(25,320,150,14);
        label7.setFont(new Font("Tahoma", Font.PLAIN, 14));
        label7.setForeground(Color.WHITE);
        panel.add(label7);

        JTextField textField7 = new JTextField();
        textField7.setBounds(200,320,140,20);
        panel.add(textField7);


        JButton update = new JButton("Update");
        update.setBounds(56,378,89,23);
        update.setBackground(Color.BLACK);
        update.setForeground(Color.WHITE);
        panel.add(update);
        update.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    conection C = new conection();
                    String q = Roomno.getSelectedItem();
                    String MobileNumber = labelMobileNumber.getText();
                    String complainRe = labelcomplainRe.getText();
                    String checkintime = labelcheckintime.getText();
                    String complainstatus = textField7.getText();
                    C.statement.executeUpdate("update complain set MobileNumber = '"+MobileNumber+"',complainRe = '"+complainRe+"',checkintime = '"+checkintime+"',complainstatus = '"+complainstatus+"'  ");
                    JOptionPane.showMessageDialog(null, "Updated Successfully");
                    setVisible(false);




                }catch (Exception E){
                    E.printStackTrace();
                }
            }
        });

        JButton back = new JButton("Back");
        back.setBounds(168,378,89,23);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Hostel0ffice();
                setVisible(false);
            }
        });

        JButton check = new JButton("Check");
        check.setBounds(281,378,89,23);
        check.setBackground(Color.BLACK);
        check.setForeground(Color.WHITE);
        panel.add(check);
        check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = Roomno.getSelectedItem();
                String q = "select * from complain where Roomno = '" + id + "'";

                try {
                    conection c = new conection();
                    ResultSet resultSet = c.statement.executeQuery(q);

                    if (resultSet.next()) {  // Use if instead of while since only one row is expected
                        labelMobileNumber.setText(resultSet.getString("MobileNumber"));
                        labelcomplainRe.setText(resultSet.getString("complainRe"));
                        labelcheckintime.setText(resultSet.getString("checkintime"));
                        textField7.setText(resultSet.getString("complainstatus"));
                    } else {
                        JOptionPane.showMessageDialog(null, "No records found for Room No: " + id);
                    }

                } catch (Exception E) {
                    E.printStackTrace();
                }



            }
        });








        setUndecorated(true);
        setLayout(null);
        setSize(800,500);
        setLocation(500,180);
        setVisible(true);
    }



    public static void main(String[] args) {
        new complainupdate();
    }


}

