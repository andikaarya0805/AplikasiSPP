package com.spp.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Kelas {
    private String id;
    private String namaKelas;
    private String jurusan;
    private String pesan;
    private final Koneksi db = new Koneksi();

    // GETTER SETTER
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNamaKelas() { return namaKelas; }
    public void setNamaKelas(String namaKelas) { this.namaKelas = namaKelas; }
    public String getJurusan() { return jurusan; }
    public void setJurusan(String jurusan) { this.jurusan = jurusan; }
    public String getPesan() { return pesan; }

    // --- 1. AMBIL SEMUA DATA (READ) ---
    public List<Kelas> getAll() {
        List<Kelas> list = new ArrayList<>();
        Connection con = null;
        try {
            con = db.getKoneksi();
            String sql = "SELECT * FROM tbkelas ORDER BY nama_kelas ASC";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            while (rs.next()) {
                Kelas k = new Kelas();
                k.setId(rs.getString("id"));
                k.setNamaKelas(rs.getString("nama_kelas"));
                k.setJurusan(rs.getString("jurusan"));
                list.add(k);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Tutup koneksi biar server tidak berat
            try { if(con != null) con.close(); } catch(Exception e){}
        }
        return list;
    }

    // --- 2. SIMPAN DATA BARU (CREATE) ---
    public boolean simpan(String nama, String jur) {
        Connection con = null;
        try {
            con = db.getKoneksi();
            String sql = "INSERT INTO tbkelas (nama_kelas, jurusan) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nama);
            ps.setString(2, jur);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            pesan = "Gagal Simpan: " + e.getMessage();
            return false;
        } finally {
            try { if(con != null) con.close(); } catch(Exception e){}
        }
    }

    // --- 3. CARI DATA (UNTUK EDIT) ---
    public boolean cari(String idCari) {
        Connection con = null;
        try {
            con = db.getKoneksi();
            String sql = "SELECT * FROM tbkelas WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, idCari);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                this.id = rs.getString("id");
                this.namaKelas = rs.getString("nama_kelas");
                this.jurusan = rs.getString("jurusan");
                return true;
            }
        } catch (Exception e) {
            pesan = "Gagal Cari: " + e.getMessage();
        } finally {
            try { if(con != null) con.close(); } catch(Exception e){}
        }
        return false;
    }

    // --- 4. UPDATE DATA ---
    public boolean update(String id, String nama, String jur) {
        Connection con = null;
        try {
            con = db.getKoneksi();
            String sql = "UPDATE tbkelas SET nama_kelas=?, jurusan=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nama);
            ps.setString(2, jur);
            ps.setString(3, id);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            pesan = "Gagal Update: " + e.getMessage();
            return false;
        } finally {
            try { if(con != null) con.close(); } catch(Exception e){}
        }
    }

    // --- 5. HAPUS DATA ---
    public boolean hapus(String idHapus) {
        Connection con = null;
        try {
            con = db.getKoneksi();
            String sql = "DELETE FROM tbkelas WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, idHapus);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            pesan = "Gagal Hapus: " + e.getMessage();
            return false;
        } finally {
            try { if(con != null) con.close(); } catch(Exception e){}
        }
    }
}