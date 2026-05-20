package view;

import javax.swing.*;
import java.awt.*;

public class DashboardView extends JFrame {

    private JPanel contentPanel;

    public DashboardView(String username) {

        setTitle("Dashboard");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        initComponents(username);
    }

    private void initComponents(String username) {

        JPanel sidebar = new JPanel();

        sidebar.setLayout(new GridLayout(6, 1, 10, 10));

        sidebar.setBackground(new Color(30, 41, 59));

        sidebar.setPreferredSize(
                new Dimension(220, 600)
        );

        JLabel lblMenu = new JLabel(
                "MENU",
                SwingConstants.CENTER
        );

        lblMenu.setForeground(Color.WHITE);

        lblMenu.setFont(
                new Font("Segoe UI", Font.BOLD, 22)
        );

        JLabel lblUser = new JLabel(
                "Login : " + username,
                SwingConstants.CENTER
        );

        lblUser.setForeground(Color.WHITE);

        JButton btnKendaraan =
                new JButton("Data Kendaraan");

        JButton btnSopir =
                new JButton("Data Sopir");

        JButton btnLogout =
                new JButton("Logout");

        styleButton(btnKendaraan);
        styleButton(btnSopir);
        styleButton(btnLogout);

        sidebar.add(lblMenu);
        sidebar.add(lblUser);
        sidebar.add(btnKendaraan);
        sidebar.add(btnSopir);
        sidebar.add(btnLogout);

        contentPanel = new JPanel(
                new CardLayout()
        );

        contentPanel.add(
                new KendaraanView(),
                "kendaraan"
        );

        contentPanel.add(
                new SopirView(),
                "sopir"
        );

        btnKendaraan.addActionListener(e -> {

            CardLayout cl =
                    (CardLayout) contentPanel.getLayout();

            cl.show(contentPanel, "kendaraan");
        });

        btnSopir.addActionListener(e -> {

            CardLayout cl =
                    (CardLayout) contentPanel.getLayout();

            cl.show(contentPanel, "sopir");
        });

        btnLogout.addActionListener(e -> {

            new LoginView().setVisible(true);

            dispose();
        });

        setLayout(new BorderLayout());

        add(sidebar, BorderLayout.WEST);

        add(contentPanel, BorderLayout.CENTER);
    }

    private void styleButton(JButton button) {

        button.setBackground(
                new Color(51, 65, 85)
        );

        button.setForeground(Color.WHITE);

        button.setFocusPainted(false);

        button.setFont(
                new Font("Segoe UI", Font.PLAIN, 16)
        );
    }
}