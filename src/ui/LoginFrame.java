package ui;

import dao.UserDAO;
import model.User;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    
    private static final long serialVersionUID = 1L;

    private final JTextField emailField;
    private final JPasswordField passwordField;
    private final JButton loginBtn, registerBtn;

    @SuppressWarnings("this-escape")
    public LoginFrame() {
        super("Login - Retailer System");
        setSize(350, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 2));

        // UI Components
        add(new JLabel("Email:"));
        emailField = new JTextField();
        add(emailField);

        add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        add(passwordField);

        loginBtn = new JButton("Login");
        registerBtn = new JButton("Register");

        add(loginBtn);
        add(registerBtn);

        // Button actions
        loginBtn.addActionListener(e -> loginUser());
        registerBtn.addActionListener(e -> openRegisterFrame());

        setVisible(true);
    }

    private void loginUser() {
        String email = emailField.getText();
        String password = new String(passwordField.getPassword());

        UserDAO dao = new UserDAO();
        User user = dao.loginUser(email, password);

        if (user == null) {
            JOptionPane.showMessageDialog(this, "Invalid credentials!");
        } else {
            JOptionPane.showMessageDialog(this, "Welcome " + user.getName());

            dispose(); // close login window

            if (user.getRole().equalsIgnoreCase("admin")) {
                javax.swing.SwingUtilities.invokeLater(() -> new AdminDashboard(user));
            } else {
                javax.swing.SwingUtilities.invokeLater(() -> new RetailerDashboard(user));
            }
        }
    }

    private void openRegisterFrame() {
        dispose();
        javax.swing.SwingUtilities.invokeLater(RegisterFrame::new);
    }
}
