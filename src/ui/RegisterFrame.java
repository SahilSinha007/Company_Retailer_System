package ui;

import dao.UserDAO;
import model.User;

import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {
    
    private static final long serialVersionUID = 1L;

    private final JTextField nameField, emailField;
    private final JPasswordField passwordField;
    private final JButton registerBtn, backBtn;

    @SuppressWarnings("this-escape")
    public RegisterFrame() {
        super("Register - Retailer System");
        setSize(350, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2));

        // UI Components
        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Email:"));
        emailField = new JTextField();
        add(emailField);

        add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        add(passwordField);

        registerBtn = new JButton("Register");
        backBtn = new JButton("Back");

        add(registerBtn);
        add(backBtn);

        // Actions
        registerBtn.addActionListener(e -> registerUser());
        backBtn.addActionListener(e -> goBack());

        setVisible(true);
    }

    private void registerUser() {
        String name = nameField.getText();
        String email = emailField.getText();
        String password = new String(passwordField.getPassword());

        User user = new User(0, name, email, password, "retailer");

        UserDAO dao = new UserDAO();
        boolean success = dao.registerUser(user);

        if (success) {
            JOptionPane.showMessageDialog(this, "Registration successful!");
            dispose();
            javax.swing.SwingUtilities.invokeLater(LoginFrame::new);
        } else {
            JOptionPane.showMessageDialog(this, "Registration failed!");
        }
    }

    private void goBack() {
        dispose();
        javax.swing.SwingUtilities.invokeLater(LoginFrame::new);
    }
}
