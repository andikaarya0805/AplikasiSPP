package com.spp.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Admin {
    private final Koneksi db = new Koneksi();
    private String pesan;
    private String namaLengkap;

    public String getPesan() { return pesan; }
    public String getNamaLengkap() { return namaLengkap; }

    public boolean login(String username, String password) {
        boolean sukses = false;
        Connection con = null;
        try {
            con = db.getKoneksi();
            String sql = "SELECT * FROM admin WHERE username = ? AND password = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                namaLengkap = rs.getString("nama_lengkap");
                sukses = true;
            } else {
                pesan = "Username atau Password Salah!";
            }
        } catch (Exception e) {
            pesan = "Error Login: " + e.getMessage();
        }
        return sukses;
    }
}