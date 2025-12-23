package com.pos;
import java.sql.*;

public class DBConnection {
    public static Connection get() throws Exception {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/pos",
            "root",
            ""
        );
    }
}
