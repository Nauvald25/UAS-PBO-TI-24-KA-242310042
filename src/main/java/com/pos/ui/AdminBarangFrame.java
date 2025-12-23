package com.pos.ui;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;
import com.pos.service.BarangService;

public class AdminBarangFrame extends JFrame {

    DefaultTableModel model;
    JTable table;

    public AdminBarangFrame() {
        setTitle("Kelola Barang");
        setSize(700,400);
        setLocationRelativeTo(null);

        model = new DefaultTableModel(
            new String[]{"ID","RFID","Nama","Harga","Stok"},0);
        table = new JTable(model);
        load();

        JButton tambah = new JButton("Tambah");
        JButton edit = new JButton("Edit");
        JButton hapus = new JButton("Hapus");

        tambah.addActionListener(e -> tambah());
        edit.addActionListener(e -> edit());
        hapus.addActionListener(e -> hapus());

        JPanel btn = new JPanel();
        btn.add(tambah); btn.add(edit); btn.add(hapus);

        add(new JScrollPane(table));
        add(btn, BorderLayout.SOUTH);
        setVisible(true);
    }

    void load() {
        try {
            model.setRowCount(0);
            ResultSet rs = BarangService.all();
            while(rs.next()){
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("rfid"),
                    rs.getString("nama"),
                    rs.getDouble("harga"),
                    rs.getInt("stok")
                });
            }
        } catch(Exception e){ e.printStackTrace(); }
    }

    void tambah() {
        try {
            BarangService.tambah(
                JOptionPane.showInputDialog("RFID"),
                JOptionPane.showInputDialog("Nama"),
                Double.parseDouble(JOptionPane.showInputDialog("Harga")),
                Integer.parseInt(JOptionPane.showInputDialog("Stok"))
            );
            load();
        } catch(Exception e){}
    }

    void edit() {
        int r = table.getSelectedRow();
        if(r==-1) return;
        try {
            BarangService.edit(
                (int)model.getValueAt(r,0),
                JOptionPane.showInputDialog("RFID"),
                JOptionPane.showInputDialog("Nama"),
                Double.parseDouble(JOptionPane.showInputDialog("Harga")),
                Integer.parseInt(JOptionPane.showInputDialog("Stok"))
            );
            load();
        } catch(Exception e){}
    }

    void hapus() {
        int r = table.getSelectedRow();
        if(r==-1) return;
        try {
            BarangService.hapus((int)model.getValueAt(r,0));
            load();
        } catch(Exception e){}
    }
}