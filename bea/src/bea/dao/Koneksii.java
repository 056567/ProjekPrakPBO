/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bea.dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author ThinkPad
 */
public class Koneksii {

    private static Connection connection;
    private static final String URL = "jdbc:mysql://localhost:3306/bea-ez";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";
    
    private static final Logger logger = Logger.getLogger(Koneksii.class.getName());

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                logger.log(Level.INFO, "Koneksi database berhasil!");
            }
        } catch (ClassNotFoundException e) {
            logger.log(Level.SEVERE, "Driver MySQL tidak ditemukan: " + e.getMessage());
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Gagal koneksi ke database: " + e.getMessage());
        }
        return connection;
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                logger.log(Level.INFO, "Koneksi database ditutup.");
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error menutup koneksi: " + e.getMessage());
        }
    }
}