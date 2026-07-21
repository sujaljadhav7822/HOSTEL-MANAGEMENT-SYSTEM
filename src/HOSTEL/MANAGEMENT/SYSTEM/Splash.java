package HOSTEL.MANAGEMENT.SYSTEM;


import javax.swing.*;

public class Splash extends JFrame {

    Splash(){
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/splash.gif"));
        JLabel label = new JLabel(imageIcon);
        label.setBounds(10,0,1350,680);
        add(label);


        setLayout(null);
        setLocation(0,0);
        setSize(1950,1090);
        setVisible(true);

        try {
            Thread.sleep(11000);
            new Dashboard();
            setVisible(false);
        }catch (Exception e){
            e.printStackTrace();
        }


    }


    public static void main(String[] args) {
        new Splash();
    }
}
