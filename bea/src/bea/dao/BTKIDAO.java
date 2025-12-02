/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bea.dao;

import bea.model.BTKI;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ThinkPad
 */
public class BTKIDAO {
    public static List<BTKI> cariBTKI(String jenisPencarian, String keyword) {
        List<BTKI> hasil = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        String sql = "";
        
        // Sesuaikan dengan struktur tabel Anda
        if ("Uraian Indonesia".equals(jenisPencarian)) {
            sql = "SELECT * FROM btki WHERE nama_barang LIKE ?";
        } else if ("HSCode".equals(jenisPencarian)) {
            sql = "SELECT * FROM btki WHERE HSCode LIKE ?";
        }
        
        try {
            conn = Koneksii.getConnection(); // Sesuaikan dengan koneksi database Anda
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, "%" + keyword + "%");
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                BTKI btki = new BTKI(
                    rs.getString("IdBTKI"),
                    rs.getString("HSCode"),
                    rs.getString("nama_barang"),
                    rs.getString("deskripsi")
                );
                hasil.add(btki);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error saat mencari data BTKI: " + e.getMessage());
        } finally {
            // Close resources
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return hasil;
    }
}
