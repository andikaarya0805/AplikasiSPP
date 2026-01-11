package com.spp.model;

import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.util.JRLoader;

public class Pembayaran {
    private final Koneksi db = new Koneksi();
    private String pesan;
    private byte[] pdfasbytes;

    public String getPesan() { return pesan; }
    public byte[] getPdfasbytes() { return pdfasbytes; }

    public boolean bayar(String nis, String bulan, String tahun, String jumlah) {
        try (Connection con = db.getKoneksi()) {
            String sql = "INSERT INTO pembayaran (nis, bulan, tahun, jumlah, tgl_bayar) VALUES (?, ?, ?, ?, CURDATE())";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nis);
            ps.setString(2, bulan);
            ps.setString(3, tahun);
            ps.setDouble(4, Double.parseDouble(jumlah));
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            pesan = e.getMessage();
            return false;
        }
    }

    public boolean cetakBukti(String nis, String bulan, String tahun, String realPath, String pathGambar) {
        try (Connection con = db.getKoneksi()) {
            File reportFile = new File(realPath);
            if (!reportFile.exists()) {
                pesan = "File .jasper tidak ditemukan!";
                return false;
            }

            Map<String, Object> parameters = new HashMap<>();
            parameters.put("nis", nis);
            parameters.put("bulan", bulan);
            parameters.put("tahun", tahun);
            parameters.put("pathGambar", pathGambar); // MENGIRIM PATH KE JRXML

            net.sf.jasperreports.engine.JasperReport jasperReport = 
                (net.sf.jasperreports.engine.JasperReport) JRLoader.loadObject(reportFile);
            
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, con);
            pdfasbytes = JasperExportManager.exportReportToPdf(jasperPrint);
            return true;
        } catch (Exception e) {
            pesan = e.getMessage();
            e.printStackTrace();
            return false;
        }
    }
}