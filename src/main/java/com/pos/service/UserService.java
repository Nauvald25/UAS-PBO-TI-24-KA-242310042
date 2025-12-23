package com.pos.service;
import java.sql.*;
import com.pos.DBConnection;

public class UserService {

    public static String login(String u, String p) throws Exception {
        PreparedStatement ps = DBConnection.get()
            .prepareStatement(
                "SELECT role FROM user WHERE username=? AND password=?");
        ps.setString(1, u);
        ps.setString(2, p);

        ResultSet rs = ps.executeQuery();
        return rs.next() ? rs.getString("role") : null;
    }
}
