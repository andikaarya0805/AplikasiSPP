package com.spp.model;

import java.sql.Connection;
import java.sql.DriverManager;

public class Koneksi {
    private Connection koneksi;

    public Connection getKoneksi() {
        if (koneksi == null) {
            try {
                // LOAD DRIVER SECARA EKSPLISIT
                Class.forName("com.mysql.cj.jdbc.Driver"); 
                
                String url = "jdbc:mysql://localhost:3306/db_sekolah?useSSL=false"; // Tambah useSSL agar aman
                String user = "root";
                String password = "";
                
                koneksi = DriverManager.getConnection(url, user, password);
            } catch (Exception e) {
                // Print error ke Output NetBeans agar kelihatan
                System.out.println("ERROR KONEKSI: " + e.toString());
                e.printStackTrace();
                return null; // Return null jika gagal
            }
        }
        return koneksi;
    }
}