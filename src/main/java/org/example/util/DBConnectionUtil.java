package org.example.util;

import java.sql.*;

public class DBConnectionUtil {
    private static final String URL = "jdbc:mysql://localhost:3306/company";
    private static final String USER = "root";
    private static final String PASSWORD = "Lalit@9528";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection
                (URL, USER, PASSWORD
                );
    }

    public static Statement getStatement() throws SQLException {
        return getConnection().createStatement();
    }

    public static PreparedStatement getPreparedStatement(String sql) throws SQLException {
        return getConnection().prepareStatement(sql);
    }
}
