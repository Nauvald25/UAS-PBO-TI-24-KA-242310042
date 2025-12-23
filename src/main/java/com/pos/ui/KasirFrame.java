package com.pos.ui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import com.pos.service.*;

public class KasirFrame extends JFrame {

    JTextField rfid = new JTextField();
    JTextArea area = new JTextArea();
    double total = 0;

    public KasirFrame() {
        setTitle("POS KASIR");
        setSize(500,400);
        setLocationRelativeTo(null);

        JButton scan = new JButton("SCAN");
        JButton bayar = new JButton("BAYAR");

        scan.addActionListener(e -> scan());
        bayar.addActionListener(e -> bayar());

        JPanel top = new JPanel(new BorderLayout());
        top.add(new JLabel("RFID Barang"), BorderLayout.WEST);
        top.add(rfid, BorderLayout.CENTER);
        top.add(scan, BorderLayout.EAST);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(area));
        add(bayar, BorderLayout.SOUTH);

        setVisible(true);
    }

    void scan() {
        try {
            String kode = rfid.getText();

            if (kode.isEmpty()) {
                JOptionPane.showMessageDialog(this,"RFID belum diisi");
                return;
            }

            ResultSet rs = BarangService.byRFID(kode);

            if (rs.next()) {
                if (rs.getInt("stok") <= 0) {
                    JOptionPane.showMessageDialog(this,"Stok habis!");
                    return;
                }

                String nama = rs.getString("nama");
                double harga = rs.getDouble("harga");

                area.append(nama + " - " + harga + "\n");
                total += harga;

                BarangService.updateStok(kode,1);
                rfid.setText("");

            } else {
                JOptionPane.showMessageDialog(this,"Barang tidak ditemukan");
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,"Error sistem");
        }
    }

    void bayar() {
        JOptionPane.showMessageDialog(this,
            "TOTAL BAYAR: Rp "+total+"\nPembayaran berhasil!");
        total = 0;
        area.setText("");
    }
}