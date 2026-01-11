package com.spp.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Siswa {
    private final Koneksi db = new Koneksi();
    private String nis, nama, kelas, pesan;

    // Getter & Setter
    public String getNis() { return nis; }
    public void setNis(String nis) { this.nis = nis; }
    
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    
    public String getKelas() { return kelas; }
    public void setKelas(String kelas) { this.kelas = kelas; }
    
    public String getPesan() { return pesan; }

    // --- 1. CARI (Untuk Form Pembayaran) ---
    public boolean cari(String nis) {
        try {
            Connection con = db.getKoneksi();
            String sql = "SELECT * FROM siswa WHERE nis = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nis);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                this.nis = rs.getString("nis");
                this.nama = rs.getString("nama_siswa");
                this.kelas = rs.getString("kelas");
                return true;
            } else {
                pesan = "Data NIS " + nis + " tidak ditemukan!";
            }
        } catch (Exception e) {
            pesan = "Error: " + e.getMessage();
        }
        return false;
    }

    // --- 2. SIMPAN BARU ---
    public boolean simpan(String nis, String nama, String kelas) {
        try {
            Connection con = db.getKoneksi();
            String sql = "INSERT INTO siswa (nis, nama_siswa, kelas) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nis);
            ps.setString(2, nama);
            ps.setString(3, kelas);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            pesan = "Gagal Simpan (NIS mungkin duplikat): " + e.getMessage();
            return false;
        }
    }

    // --- 3. UPDATE / EDIT DATA ---
    public boolean update(String nis, String nama, String kelas) {
        try {
            Connection con = db.getKoneksi();
            String sql = "UPDATE siswa SET nama_siswa = ?, kelas = ? WHERE nis = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nama);
            ps.setString(2, kelas);
            ps.setString(3, nis);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            pesan = "Gagal Update: " + e.getMessage();
            return false;
        }
    }

    // --- 4. HAPUS DATA ---
    public boolean hapus(String nis) {
        try {
            Connection con = db.getKoneksi();
            String sql = "DELETE FROM siswa WHERE nis = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nis);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            pesan = "Gagal Hapus (Mungkin ada data pembayaran terkait): " + e.getMessage();
            return false;
        }
    }

    // --- 5. AMBIL SEMUA DATA (List) ---
    public List<Siswa> getAll() {
        List<Siswa> list = new ArrayList<>();
        try {
            Connection con = db.getKoneksi();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM siswa ORDER BY nis ASC");
            while (rs.next()) {
                Siswa s = new Siswa();
                s.setNis(rs.getString("nis"));
                s.setNama(rs.getString("nama_siswa"));
                s.setKelas(rs.getString("kelas"));
                list.add(s);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}