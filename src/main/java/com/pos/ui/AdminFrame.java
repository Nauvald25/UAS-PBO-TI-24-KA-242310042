package com.pos.ui;

import javax.swing.*;
import java.awt.*;   
import com.pos.service.*;

public class AdminFrame extends JFrame {

    public AdminFrame() {
        setTitle("ADMIN PANEL");
        setSize(500,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5,1,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JButton dashboard = new JButton("Dashboard");
        JButton barang = new JButton("Kelola Barang");
        JButton member = new JButton("Kelola Member RFID");
        JButton laporan = new JButton("Laporan Penjualan");
        JButton logout = new JButton("Logout");

        dashboard.addActionListener(e -> new AdminDashboardFrame());
        barang.addActionListener(e -> new AdminBarangFrame());
        member.addActionListener(e -> new AdminMemberFrame());
        laporan.addActionListener(e -> new LaporanFrame());
        logout.addActionListener(e -> dispose());

        panel.add(dashboard);
        panel.add(barang);
        panel.add(member);
        panel.add(laporan);
        panel.add(logout);

        add(panel);
        setVisible(true);
    }
}
