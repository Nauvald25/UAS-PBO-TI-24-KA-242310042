package com.pos.service;

import com.pos.DBConnection;
import java.sql.*;

public class LaporanService {

    public static void tampil() {
        try (Connection c = DBConnection.getConnection()) {
            ResultSet r = c.createStatement()
              .executeQuery("SELECT * FROM transaksi");
            System.out.println("ID | Tanggal | Total");
            while (r.next()) {
                System.out.println(
                  r.getInt("id")+" | "+
                  r.getTimestamp("tanggal")+" | "+
                  r.getDouble("total"));
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
}
