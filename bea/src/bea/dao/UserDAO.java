/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bea.dao;
  
import bea.model.User;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ThinkPad
 */
public class UserDAO {

    private static final Logger logger = Logger.getLogger(UserDAO.class.getName());
    
    // Method untuk login - hanya membaca data user
    public static User login(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        
        try (Connection conn = Koneksii.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, username);
            stmt.setString(2, password);
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                User user = new User();
                user.setUsername(rs.getString("username"));
                user.setNama(rs.getString("nama"));
                user.setNik(rs.getString("nik"));
                user.setDomisili(rs.getString("domisili"));
                user.setRole(rs.getString("role"));
                return user;
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error saat login: " + e.getMessage());
        }
        return null;
    }
    
    // Method untuk mendapatkan data user by username - hanya membaca
    public static User getUserByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";
        
        try (Connection conn = Koneksii.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                User user = new User();
                user.setUsername(rs.getString("username"));
                user.setNama(rs.getString("nama"));
                user.setNik(rs.getString("nik"));
                user.setDomisili(rs.getString("domisili"));
                user.setRole(rs.getString("role"));
                return user;
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error mendapatkan user: " + e.getMessage());
        }
        return null;
    }
    
    // Method untuk cek apakah username sudah ada - hanya membaca
    public static boolean isUsernameExists(String username) {
        String sql = "SELECT username FROM users WHERE username = ?";
        
        try (Connection conn = Koneksii.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            return rs.next(); // return true jika username sudah ada
            
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error cek username: " + e.getMessage());
            return false;
        }
    }
    
    // Method untuk mendapatkan semua user (jika perlu) - hanya membaca
    public static java.util.List<User> getAllUsers() {
        String sql = "SELECT * FROM users";
        java.util.List<User> userList = new java.util.ArrayList<>();
        
        try (Connection conn = Koneksii.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                User user = new User();
                user.setUsername(rs.getString("username"));
                user.setNama(rs.getString("nama"));
                user.setNik(rs.getString("nik"));
                user.setDomisili(rs.getString("domisili"));
                user.setRole(rs.getString("role"));
                userList.add(user);
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error mendapatkan semua user: " + e.getMessage());
        }
        return userList;
    }
}