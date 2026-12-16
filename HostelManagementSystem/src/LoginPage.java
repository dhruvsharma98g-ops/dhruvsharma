
import javax.swing.*;
import java.awt.*;

public class LoginPage extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginPage() {

        setTitle("Hostel Management System - Admin Login");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 244, 248));

        JLabel heading = new JLabel("HOSTEL MANAGEMENT");
        heading.setFont(new Font("Arial", Font.BOLD, 23));
        heading.setBounds(75, 30, 300, 35);
        panel.add(heading);

        JLabel subHeading = new JLabel("ADMIN LOGIN");
        subHeading.setFont(new Font("Arial", Font.BOLD, 16));
        subHeading.setBounds(165, 75, 150, 25);
        panel.add(subHeading);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(65, 125, 100, 25);
        panel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(165, 125, 200, 30);
        panel.add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(65, 175, 100, 25);
        panel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(165, 175, 200, 30);
        panel.add(passwordField);

        JButton loginButton = new JButton("LOGIN");
        loginButton.setBounds(165, 230, 120, 35);
        panel.add(loginButton);

        loginButton.addActionListener(e -> login());

        add(panel);
    }

    private void login() {

        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (username.equals("admin") && password.equals("admin123")) {

           JOptionPane.showMessageDialog(this,
        "Login Successful!");

dispose();
new Dashboard().setVisible(true);

            // Dashboard next step mein banayenge

        } else {

            JOptionPane.showMessageDialog(this,
                    "Invalid Username or Password!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginPage().setVisible(true);
        });
    }
}

