package com.pos.service;
import java.sql.*;
import com.pos.DBConnection;

public class TransaksiService {

    public static int buatTransaksi(double total) throws Exception {
        PreparedStatement ps = DBConnection.get()
            .prepareStatement(
              "INSERT INTO transaksi(total) VALUES(?)",
              Statement.RETURN_GENERATED_KEYS
            );
        ps.setDouble(1, total);
        ps.execute();

        ResultSet rs = ps.getGeneratedKeys();
        return rs.next() ? rs.getInt(1) : 0;
    }

    public static void detail(
        int id,String rfid,String nama,double harga,int qty
    ) throws Exception {
        PreparedStatement ps = DBConnection.get()
            .prepareStatement(
              "INSERT INTO transaksi_detail(transaksi_id,rfid,nama,harga,qty) VALUES (?,?,?,?,?)");
        ps.setInt(1, id);
        ps.setString(2, rfid);
        ps.setString(3, nama);
        ps.setDouble(4, harga);
        ps.setInt(5, qty);
        ps.execute();

        BarangService.updateStok(rfid, qty);
    }
}
