/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bg.uevarna.upr.kursova.rabota;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author User
 */
public class Connect implements AutoCloseable {

    private static final String DEFAULT_URL = "jdbc:sqlite:database.db";

    private final Connection conn;

    public Connect() throws SQLException {
        this(DEFAULT_URL);
    }

    public Connect(String url) throws SQLException {
        this.conn = DriverManager.getConnection(url);
    }

    public Connection getConnection() {
        return conn;
    }

    @Override
    public void close() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException ex) {
            System.err.println("Грешка при затваряне на връзката: " + ex.getMessage());
        }
    }
}
