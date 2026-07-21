package HOSTEL.MANAGEMENT.SYSTEM;

import net.proteanit.sql.DbUtils;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class SearchRoom1 extends JFrame implements ActionListener {
    JCheckBox checkBox;
    Choice choice;
    JTable table;
    JButton searchBtn, backBtn;
    JScrollPane scrollPane;

    SearchRoom1() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(3, 45, 48));
        panel.setBounds(5, 5, 690, 490);
        panel.setLayout(null);
        add(panel);

        JLabel searchForRoom = new JLabel("Search For Room");
        searchForRoom.setBounds(250, 11, 186, 31);
        searchForRoom.setForeground(Color.WHITE);
        searchForRoom.setFont(new Font("Tahoma", Font.BOLD, 20));
        panel.add(searchForRoom);

        JLabel rbt = new JLabel("Room Bed Type:");
        rbt.setBounds(50, 73, 120, 20);
        rbt.setForeground(Color.WHITE);
        rbt.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(rbt);

        checkBox = new JCheckBox("Only Display Available");
        checkBox.setBounds(400, 69, 205, 23);
        checkBox.setForeground(Color.WHITE);
        checkBox.setBackground(new Color(3, 45, 48));
        panel.add(checkBox);

        choice = new Choice();
        choice.add("Single Bed");
        choice.add("Double Bed");
        choice.setBounds(170, 70, 120, 20);
        panel.add(choice);

        table = new JTable();
        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 150, 650, 200);
        panel.add(scrollPane);

        searchBtn = new JButton("Search");
        searchBtn.setBounds(200, 400, 120, 30);
        searchBtn.setBackground(Color.BLACK);
        searchBtn.setForeground(Color.WHITE);
        searchBtn.addActionListener(this);
        panel.add(searchBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(380, 400, 120, 30);
        backBtn.setBackground(Color.BLACK);
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(this);
        panel.add(backBtn);

        loadRoomData(); // Load data on startup

        setUndecorated(true);
        setLayout(null);
        setLocation(500, 200);
        setSize(700, 500);
        setVisible(true);
    }

    private void loadRoomData() {
        try {
            conection c = new conection();
            String q = "SELECT * FROM room";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchBtn) {
            String query;

            if (checkBox.isSelected()) {
                query = "SELECT * FROM room WHERE availability = 'Available' AND bed_type = '" + choice.getSelectedItem() + "'";

            } else {
                query = "SELECT * FROM room WHERE bed_type = '" + choice.getSelectedItem() + "'";
            }

            try {
                conection c = new conection();
                ResultSet resultSet = c.statement.executeQuery(query);
                table.setModel(DbUtils.resultSetToTableModel(resultSet));
                table.revalidate();
                table.repaint();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource()==backBtn) {
            new Student();
            setVisible(false);
        }





    }

    public static void main(String[] args) {
        new SearchRoom1();
    }
}

