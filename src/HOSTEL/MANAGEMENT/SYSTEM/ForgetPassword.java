package HOSTEL.MANAGEMENT.SYSTEM;



import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class ForgetPassword extends JFrame implements ActionListener {
    JTextField tfusername,tfname,tfquestion,tfanswer,tfpassword;
    JButton Back,search,retrieve;

    ForgetPassword(){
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

        JLabel label3 = new JLabel("Security Question");
        label3.setBounds(40,120,100,30);
        label3.setFont(new Font("Tahoma",Font.BOLD,16));
        label3.setForeground(new Color(255,255,255));
        add(label3);
        tfquestion = new JTextField();
        tfquestion.setBounds(150,120,150,30);
        tfquestion.setForeground(Color.WHITE);
        tfquestion.setFont(new Font("Tahoma",Font.PLAIN,15));
        tfquestion.setBackground(new Color(26,104,110));
        add(tfquestion);


        JLabel label4 = new JLabel("Answer");
        label4.setBounds(40,170,100,30);
        label4.setFont(new Font("Tahoma",Font.BOLD,16));
        label4.setForeground(new Color(255,255,255));
        add(label4);
        tfanswer = new JTextField();
        tfanswer.setBounds(150,170,150,30);
        tfanswer.setForeground(Color.WHITE);
        tfanswer.setFont(new Font("Tahoma",Font.PLAIN,15));
        tfanswer.setBackground(new Color(26,104,110));
        add(tfanswer);


        JLabel label5 = new JLabel("Password");
        label5.setBounds(40,220,100,30);
        label5.setFont(new Font("Tahoma",Font.BOLD,16));
        label5.setForeground(new Color(255,255,255));
        add(label5);
        tfpassword = new JTextField();
        tfpassword.setBounds(150,220,150,30);
        tfpassword.setForeground(Color.WHITE);
        tfpassword.setBackground(new Color(26,104,110));
        add(tfpassword);




        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/login.gif"));
        Image I1 = imageIcon.getImage().getScaledInstance(255,200,Image.SCALE_DEFAULT);
        JLabel label = new JLabel(imageIcon);
        label.setBounds(520,20,255,200);
        add(label);



        search = new JButton("search");
        search.setBounds(350,20,120,30);
        search.setFont(new Font("serif",Font.BOLD,15));
        search.setBackground(Color.BLACK);
        search.setForeground(Color.WHITE);
        search.addActionListener(this);
        add(search);

        retrieve = new JButton("retrieve");
        retrieve.setBounds(350,170,120,30);
        retrieve.setFont(new Font("serif",Font.BOLD,15));
        retrieve.setBackground(Color.BLACK);
        retrieve.setForeground(Color.WHITE);
        retrieve.addActionListener(this);
        add(retrieve);



        Back = new JButton(" Back");
        Back.setBounds(100,400,120,30);
        Back.setFont(new Font("serif",Font.BOLD,15));
        Back.setBackground(Color.BLACK);
        Back.setForeground(Color.WHITE);
        Back.addActionListener(this);
        add( Back);







        getContentPane().setBackground(new Color(0,0,0));
        setLayout(null);
        setLocation(400,200);
        setSize(900,500);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == Back){
            new Login3();
            setVisible(false);
        }
        if(e.getSource() ==  retrieve){
            try{
                String query ="select * from account where answer = '"+tfanswer.getText()+"' AND username = '"+tfusername.getText()+"'";
                conection c = new conection();
                ResultSet rs =  c.statement.executeQuery(query);
                while(rs.next()){
                    tfpassword.setText(rs.getString("password"));


                }

            }catch(Exception e1){
                e1.printStackTrace();
            }
        }
        if(e.getSource() == search ){
            try{
                String query ="select * from account where username = '"+tfusername.getText()+"'";
                conection c = new conection();
                ResultSet rs =  c.statement.executeQuery(query);
                while(rs.next()){
                    tfname.setText(rs.getString("name"));
                    tfquestion.setText( rs.getString("question"));

                }

            }catch(Exception E1){
                E1.printStackTrace();
            }
        }


    }

    public static void main(String[] args) {
        new ForgetPassword();

    }

}







