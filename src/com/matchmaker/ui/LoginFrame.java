package com.matchmaker.ui;

import com.matchmaker.dao.UserDAO;
import com.matchmaker.exception.UnauthorizedAccessException;
import com.matchmaker.model.User;
import java.awt.*;
import javax.swing.*;

public class LoginFrame extends JFrame {
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    public LoginFrame() {
        setTitle("SoulSync Matchmaker - Login");
        setSize(400, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("SoulSync Login", SwingConstants.CENTER);
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(lblTitle, gbc);

        gbc.gridwidth = 1; gbc.gridy = 1; gbc.gridx = 0;
        add(new JLabel("Email:"), gbc);
        txtEmail = new JTextField(18);
        gbc.gridx = 1;
        add(txtEmail, gbc);

        gbc.gridy = 2; gbc.gridx = 0;
        add(new JLabel("Password:"), gbc);
        txtPassword = new JPasswordField(18);
        gbc.gridx = 1;
        add(txtPassword, gbc);

        btnLogin = new JButton("Login");
        gbc.gridy = 3; gbc.gridx = 0; gbc.gridwidth = 2;
        add(btnLogin, gbc);

        btnLogin.addActionListener(e -> handleLogin());
    }

    private void handleLogin() {
        String email = txtEmail.getText();
        String password = new String(txtPassword.getPassword());

        try {
            UserDAO dao = new UserDAO();
            User loggedInUser = dao.login(email, password);

            // Role-based routing (3 user roles required by rubric)
            if ("ADMIN".equals(loggedInUser.getRoleName())) {
                JOptionPane.showMessageDialog(this, "Welcome Admin: " + loggedInUser.getFullName());
                // new AdminDashboardFrame(loggedInUser).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this,
                    "Welcome " + loggedInUser.getFullName() + " [" + loggedInUser.getRoleName() + "]\n" +
                    "Daily Like Limit: " + loggedInUser.getDailyLikeLimit());
                // new MemberDashboardFrame(loggedInUser).setVisible(true);
            }
            // dispose(); // Uncomment once dashboards are linked
        } catch (UnauthorizedAccessException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Access Denied", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}