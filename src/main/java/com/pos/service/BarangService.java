package com.pos.service;

import java.sql.*;
import com.pos.DBConnection;

public class BarangService {


    public static ResultSet byRFID(String rfid) throws Exception {
        PreparedStatement ps = DBConnection.get()
            .prepareStatement(
                "SELECT * FROM barang WHERE rfid = ?"
            );
        ps.setString(1, rfid);
        return ps.executeQuery();
    }

 
    public static void updateStok(String rfid, int qty) throws Exception {
        PreparedStatement ps = DBConnection.get()
            .prepareStatement(
                "UPDATE barang SET stok = stok - ? WHERE rfid = ? AND stok >= ?"
            );
        ps.setInt(1, qty);
        ps.setString(2, rfid);
        ps.setInt(3, qty);
        ps.executeUpdate();
    }


    public static ResultSet all() throws Exception {
        return DBConnection.get()
            .createStatement()
            .executeQuery("SELECT * FROM barang");
    }

    public static void tambah(String rfid, String nama, double harga, int stok)
    throws Exception {
        PreparedStatement ps = DBConnection.get()
            .prepareStatement(
                "INSERT INTO barang (rfid,nama,harga,stok) VALUES (?,?,?,?)"
            );
        ps.setString(1, rfid);
        ps.setString(2, nama);
        ps.setDouble(3, harga);
        ps.setInt(4, stok);
        ps.executeUpdate();
    }

    public static void edit(int id, String rfid, String nama,
                            double harga, int stok)
    throws Exception {
        PreparedStatement ps = DBConnection.get()
            .prepareStatement(
                "UPDATE barang SET rfid=?, nama=?, harga=?, stok=? WHERE id=?"
            );
        ps.setString(1, rfid);
        ps.setString(2, nama);
        ps.setDouble(3, harga);
        ps.setInt(4, stok);
        ps.setInt(5, id);
        ps.executeUpdate();
    }

    public static void hapus(int id) throws Exception {
        PreparedStatement ps = DBConnection.get()
            .prepareStatement(
                "DELETE FROM barang WHERE id=?"
            );
        ps.setInt(1, id);
        ps.executeUpdate();
    }
}



