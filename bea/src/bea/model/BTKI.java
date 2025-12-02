/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bea.model;

/**
 *
 * @author ThinkPad
 */
public class BTKI {
    private String idBTKI;
    private String hsCode;
    private String namaBarang;
    private String deskripsi;
    
    // Constructor
    public BTKI(String idBTKI, String hsCode, String namaBarang, String deskripsi) {
        this.idBTKI = idBTKI;
        this.hsCode = hsCode;
        this.namaBarang = namaBarang;
        this.deskripsi = deskripsi;
    }
    
    // Getters and Setters
    public String getIdBTKI() { return idBTKI; }
    public void setIdBTKI(String idBTKI) { this.idBTKI = idBTKI; }
    
    public String getHsCode() { return hsCode; }
    public void setHsCode(String hsCode) { this.hsCode = hsCode; }
    
    public String getNamaBarang() { return namaBarang; }
    public void setNamaBarang(String namaBarang) { this.namaBarang = namaBarang; }
    
    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }
}
