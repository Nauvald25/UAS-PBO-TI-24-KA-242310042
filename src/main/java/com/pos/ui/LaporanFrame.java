package com.pos.ui;

import javax.swing.*;
import java.sql.*;
import com.pos.DBConnection;

public class LaporanFrame extends JFrame {

    JTextArea area = new JTextArea();

    public LaporanFrame() {
        setTitle("Laporan Penjualan");
        setSize(500,400);
        setLocationRelativeTo(null);

        load();
        add(new JScrollPane(area));
        setVisible(true);
    }

    void load() {
        try {
            ResultSet rs = DBConnection.get()
                .createStatement()
                .executeQuery("SELECT * FROM transaksi");

            while(rs.next()){
                area.append(
                    rs.getInt("id")+" | "+
                    rs.getDouble("total")+" | "+
                    rs.getTimestamp("tanggal")+"\n"
                );
            }
        } catch(Exception e){}
    }
}