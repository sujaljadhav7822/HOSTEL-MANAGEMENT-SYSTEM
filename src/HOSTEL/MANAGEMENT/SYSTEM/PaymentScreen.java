package HOSTEL.MANAGEMENT.SYSTEM;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URI;

public class PaymentScreen extends JFrame {

    public PaymentScreen() {
        setTitle("Payment Screen");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        JButton backButton = new JButton("Back");

        // Open URL automatically when the window is opened
        openWebpage("https://razorpay.me/@MithilaHostea11");

        // Action Listener for Back button
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                new Student();
            }
        });

        add(backButton);
    }

    // Method to open a webpage in the default browser
    private void openWebpage(String url) {
        try {
            Desktop.getDesktop().browse(new URI(url));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PaymentScreen().setVisible(true));
    }
}
