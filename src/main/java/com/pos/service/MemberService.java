package com.pos.service;

import java.sql.*;
import com.pos.DBConnection;

public class MemberService {

    public static void tambah(String rfid, String nama) throws Exception {
        PreparedStatement p = DBConnection.get().prepareStatement(
            "INSERT INTO member VALUES(null,?,?,0)");
        p.setString(1, rfid);
        p.setString(2, nama);
        p.execute();
    }

    public static ResultSet all() throws Exception {
        return DBConnection.get()
            .createStatement()
            .executeQuery("SELECT * FROM member");
    }
}
