
import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard() {

        setTitle("Hostel Management System - Dashboard");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 244, 248));

        JLabel heading = new JLabel("HOSTEL MANAGEMENT SYSTEM");
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setBounds(100, 30, 450, 40);
        panel.add(heading);

        JButton studentButton = new JButton("Student Management");
        studentButton.setBounds(150, 110, 300, 45);
        panel.add(studentButton);

        JButton roomButton = new JButton("Room Management");
        roomButton.setBounds(150, 175, 300, 45);
        panel.add(roomButton);

        JButton allocationButton = new JButton("Room Allocation");
        allocationButton.setBounds(150, 240, 300, 45);
        panel.add(allocationButton);

        JButton feeButton = new JButton("Fee Management");
        feeButton.setBounds(150, 305, 300, 45);
        panel.add(feeButton);

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBounds(220, 385, 160, 40);
        panel.add(logoutButton);

       studentButton.addActionListener(e ->
        new StudentManagement().setVisible(true));

        roomButton.addActionListener(e ->
        new RoomManagement().setVisible(true));

        allocationButton.addActionListener(e ->
        new RoomAllocation().setVisible(true));

feeButton.addActionListener(e ->
        new FeeManagement().setVisible(true));
        logoutButton.addActionListener(e -> {
            dispose();
            new LoginPage().setVisible(true);
        });

        add(panel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Dashboard().setVisible(true);
        });
    }
}
