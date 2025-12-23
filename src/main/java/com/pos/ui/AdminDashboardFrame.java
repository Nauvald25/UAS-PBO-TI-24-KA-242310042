package com.pos.ui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import com.pos.DBConnection;

public class AdminDashboardFrame extends JFrame {

    JLabel total, transaksi, terlaris, hariIni;

    public AdminDashboardFrame() {
        setTitle("Dashboard Admin");
        setSize(600,350);
        setLocationRelativeTo(null);

        JPanel p = new JPanel(new GridLayout(2,2,15,15));
        p.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        total = box("Total Penjualan");
        transaksi = box("Jumlah Transaksi");
        terlaris = box("Barang Terlaris");
        hariIni = box("Penjualan Hari Ini");

        p.add(total); p.add(transaksi);
        p.add(terlaris); p.add(hariIni);

        add(p);
        load();
        setVisible(true);
    }

    JLabel box(String t) {
        JLabel l = new JLabel(t+": 0", SwingConstants.CENTER);
        l.setFont(new Font("Arial", Font.BOLD, 16));
        l.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        return l;
    }

    void load() {
        try {
            Connection c = DBConnection.get();
            ResultSet rs;

            rs = c.createStatement().executeQuery(
                "SELECT IFNULL(SUM(total),0) FROM transaksi");
            if(rs.next()) total.setText("Total Penjualan: Rp "+rs.getDouble(1));

            rs = c.createStatement().executeQuery(
                "SELECT COUNT(*) FROM transaksi");
            if(rs.next()) transaksi.setText("Jumlah Transaksi: "+rs.getInt(1));

            rs = c.createStatement().executeQuery(
                "SELECT nama, SUM(qty) FROM transaksi_detail GROUP BY nama ORDER BY SUM(qty) DESC LIMIT 1");
            if(rs.next()) terlaris.setText("Terlaris: "+rs.getString(1));

            rs = c.createStatement().executeQuery(
                "SELECT IFNULL(SUM(total),0) FROM transaksi WHERE DATE(tanggal)=CURDATE()");
            if(rs.next()) hariIni.setText("Hari Ini: Rp "+rs.getDouble(1));

        } catch(Exception e){ e.printStackTrace(); }
    }
}