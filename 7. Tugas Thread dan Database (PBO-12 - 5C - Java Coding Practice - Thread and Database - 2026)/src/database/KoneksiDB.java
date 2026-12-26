package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class KoneksiDB {
    private static final String URL = "jdbc:mysql://localhost:3306/pbo_inventaris_db?connectTimeout=3000";
    private static final String USER = "root";
    private static final String PASS = "";

    private KoneksiDB() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
