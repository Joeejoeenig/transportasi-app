package view;

import controller.LoginController;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;

    public LoginView() {

        setTitle("Login");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel lblTitle = new JLabel(
                "SISTEM TRANSPORTASI",
                SwingConstants.CENTER
        );

        lblTitle.setFont(
                new Font("Segoe UI", Font.BOLD, 20)
        );

        txtUsername = new JTextField();
        txtPassword = new JPasswordField();

        JButton btnLogin = new JButton("LOGIN");

        btnLogin.setBackground(new Color(37, 99, 235));
        btnLogin.setForeground(Color.WHITE);

        btnLogin.addActionListener(e -> loginAction());

        panel.add(lblTitle);
        panel.add(new JLabel("Username"));
        panel.add(txtUsername);
        panel.add(new JLabel("Password"));
        panel.add(txtPassword);

        add(panel, BorderLayout.CENTER);
        add(btnLogin, BorderLayout.SOUTH);
    }

    private void loginAction() {

        String username = txtUsername.getText();

        String password =
                String.valueOf(txtPassword.getPassword());

        if(username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Username dan Password wajib diisi!"
            );

            return;
        }

        LoginController controller =
                new LoginController();

        boolean login =
                controller.login(username, password);

        if(login) {

            JOptionPane.showMessageDialog(
                    this,
                    "Login berhasil!"
            );

            DashboardView dashboard =
                    new DashboardView(username);

            dashboard.setVisible(true);

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Username atau Password salah!"
            );
        }
    }
}