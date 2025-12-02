/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bea.model;

/**
 *
 * @author ThinkPad
 */
public class LartasM {
    private String hsCode;
    private String deskripsi;
    private String penerbitLartas;
    
    // Constructor dengan 3 parameter
    public LartasM(String hsCode, String deskripsi, String penerbitLartas) {
        this.hsCode = hsCode;
        this.deskripsi = deskripsi;
        this.penerbitLartas = penerbitLartas;
    }
    
    // Tambahkan constructor default
    public LartasM () {
        // Constructor kosong
    }
    
    // Getter dan Setter
    public String getHsCode() { return hsCode; }
    public void setHsCode(String hsCode) { this.hsCode = hsCode; }
    
    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }
    
    public String getPenerbitLartas() { return penerbitLartas; }
    public void setPenerbitLartas(String penerbitLartas) { this.penerbitLartas = penerbitLartas; }
}