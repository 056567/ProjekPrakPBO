/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bea.dao;

import bea.model.LartasM;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author ThinkPad
 */
public class LartasDAO {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LartasDAO.class.getName());
    
    public static LartasM cariLartasByHsCode(String hsCode) {
        LartasM lartas = null;

        // Jika lartas dan btki terhubung via HSCode
        String query = "SELECT b.HSCode, b.deskripsi, l.lembaga_perizinan as penerbit_lartas " +
                       "FROM lartas l " +
                       "JOIN btki b ON l.idBTKI = b.idBTKI " +
                       "WHERE b.HSCode = ?";

        try (Connection conn = Koneksii.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, hsCode);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                lartas = new LartasM(
                    rs.getString("HSCode"),
                    rs.getString("deskripsi"), 
                    rs.getString("penerbit_lartas")
                );
            }

        } catch (SQLException e) {
            logger.log(java.util.logging.Level.SEVERE, "Error mencari LARTAS: " + e.getMessage());
        }

        return lartas;
    }
}