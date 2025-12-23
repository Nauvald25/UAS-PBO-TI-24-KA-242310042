package com.pos.ui;

import javax.swing.*;
import java.awt.*;
import com.pos.service.UserService;

public class LoginFrame extends JFrame {

    JTextField user = new JTextField();
    JPasswordField pass = new JPasswordField();

    public LoginFrame() {
        setTitle("POS SYSTEM");
        setSize(350,250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20,30,20,30));
        panel.setBackground(Color.WHITE);

        JLabel title = new JLabel("LOGIN POS", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        user.setMaximumSize(new Dimension(300,35));
        pass.setMaximumSize(new Dimension(300,35));

        JButton login = new JButton("LOGIN");
        login.setBackground(new Color(0,123,255));
        login.setForeground(Color.WHITE);
        login.setFocusPainted(false);
        login.setFont(new Font("Arial", Font.BOLD, 14));
        login.setAlignmentX(Component.CENTER_ALIGNMENT);

        login.addActionListener(e -> masuk());

        panel.add(title);
        panel.add(Box.createVerticalStrut(20));
        panel.add(new JLabel("Username"));
        panel.add(user);
        panel.add(Box.createVerticalStrut(10));
        panel.add(new JLabel("Password"));
        panel.add(pass);
        panel.add(Box.createVerticalStrut(20));
        panel.add(login);

        add(panel);
        setVisible(true);
    }

    void masuk() {
        try {
            String role = UserService.login(
                user.getText(),
                new String(pass.getPassword())
            );

            if ("ADMIN".equals(role)) {
                new AdminFrame();
                dispose();
            } else if ("KASIR".equals(role)) {
                new KasirFrame();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,"Login gagal");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
