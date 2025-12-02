/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bea.model;

/**
 *
 * @author ThinkPad
 */
public class User {

    private String username;
    private String password; 
    private String nama;
    private String nik;
    private String domisili;
    private String role;
    
    // Constructor
    public User() {}
    
    public User(String username, String nama, String nik, String domisili, String role) {
        this.username = username;
        this.nama = nama;
        this.nik = nik;
        this.domisili = domisili;
        this.role = role;
    }
    
    // Getter dan Setter
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    
    public String getNik() { return nik; }
    public void setNik(String nik) { this.nik = nik; }
    
    public String getDomisili() { return domisili; }
    public void setDomisili(String domisili) { this.domisili = domisili; }
    
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}