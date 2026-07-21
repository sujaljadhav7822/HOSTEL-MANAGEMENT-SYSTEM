package HOSTEL.MANAGEMENT.SYSTEM;



import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Paytm extends JFrame implements ActionListener{
    Paytm(){
        setBounds(200,100,1000,500);
        JEditorPane pane=new JEditorPane();
        pane.setEditable(false);

        ImageIcon i7 = new ImageIcon(ClassLoader.getSystemResource("icon/pay.jpg"));
        Image i8 = i7.getImage().getScaledInstance(250, 400, Image.SCALE_DEFAULT);
        ImageIcon i9 = new ImageIcon(i8);
        JLabel l4 = new JLabel(i9);
        l4.setBounds(550, 60, 250, 400);
        add(l4);
        try{
            pane.setPage("https://paytm.com/rent.payment");
        }catch(Exception e){
            pane.setContentType("text/html");
            pane.setText("<html>Could Not Load, 502 badway </html>");
        }

        JScrollPane sp=new JScrollPane(pane);
        getContentPane().add(sp);

        JButton back=new JButton("Back");
        back.setBounds(610,20,80,40);
        back.addActionListener(this);
        pane.add(back);

        setVisible(true);

    }

    public void actionPerformed(ActionEvent ae){
        setVisible(false);
        new Payment();
    }
    public static void main(String[] args){
        new Paytm().setVisible(true);
    }
}