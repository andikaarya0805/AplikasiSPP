package com.spp.controller;

import com.spp.model.Pembayaran;
import com.spp.model.Siswa;
import com.spp.view.MainForm;
import java.io.IOException;
import java.io.OutputStream;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "SppController", urlPatterns = {"/SppController"})
public class SppController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        if (request.getSession().getAttribute("sudah_login") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Siswa modelSiswa = new Siswa();
        Pembayaran modelBayar = new Pembayaran();
        String tombol = request.getParameter("tombol");
        String nis = request.getParameter("nis");
        String bulan = request.getParameter("bulan");
        String tahun = request.getParameter("tahun");
        String jumlah = request.getParameter("jumlah");
        
        String namaSiswa = "", kelasSiswa = "", pesanInfo = "";

        if (tombol == null) tombol = "";
        if (nis == null) nis = "";
        
        if (!nis.equals("")) {
            if (modelSiswa.cari(nis)) {
                namaSiswa = modelSiswa.getNama();
                kelasSiswa = modelSiswa.getKelas();
            } else { pesanInfo = "❌ Siswa tidak ditemukan!"; }
        }

        if (tombol.equals("Bayar")) {
            if (modelBayar.bayar(nis, bulan, tahun, jumlah)) {
                pesanInfo = "✅ Pembayaran Berhasil Disimpan!";
            } else { pesanInfo = "⚠️ " + modelBayar.getPesan(); }
        } 
        else if (tombol.equals("Cetak Bukti")) {
             // MENGAMBIL PATH ABSOLUT DARI SERVER
             String pathReport = getServletContext().getRealPath("/reports/BuktiPembayaran.jasper");
             String pathGambar = getServletContext().getRealPath("/reports/flower1.png");
             
             // Debug ke console untuk memastikan path tidak null
             System.out.println("Path Jasper: " + pathReport);
             System.out.println("Path Gambar: " + pathGambar);

             if (modelBayar.cetakBukti(nis, bulan, tahun, pathReport, pathGambar)) {
                byte[] pdf = modelBayar.getPdfasbytes();
                if (pdf != null) {
                    response.setHeader("Content-Disposition", "inline; filename=Bukti_" + nis + ".pdf");
                    response.setContentType("application/pdf");
                    response.setContentLength(pdf.length);
                    try (OutputStream out = response.getOutputStream()) {
                        out.write(pdf); out.flush();
                    }
                    return;
                }
            } else {
                pesanInfo = "⚠️ Gagal Cetak: " + modelBayar.getPesan();
            }
        }

        String konten = "<div style='padding:20px;'><h2 style='color:#3B4CCA;'>💳 Transaksi SPP</h2>";
        if (!pesanInfo.equals("")) {
            konten += "<div style='background:#f8d7da; padding:10px; margin-bottom:10px;'>"+pesanInfo+"</div>";
        }
        konten += "<form action='SppController' method='post' style='background:white; padding:30px; border-radius:20px; box-shadow:0 5px 15px rgba(0,0,0,0.1);'>";
        konten += "NIS: <input type='text' name='nis' value='"+nis+"'> <input type='submit' name='tombol' value='Cari'><br><br>";
        konten += "Nama: <b>"+namaSiswa+"</b> | Kelas: <b>"+kelasSiswa+"</b><br><br>";
        konten += "Bulan: <input type='text' name='bulan' value='"+bulan+"'> Tahun: <input type='text' name='tahun' value='"+tahun+"'><br><br>";
        konten += "Jumlah Rp: <input type='text' name='jumlah' value='"+jumlah+"'><br><br>";
        konten += "<input type='submit' name='tombol' value='Bayar'> <input type='submit' name='tombol' value='Cetak Bukti'>";
        konten += "</form></div>";

        new MainForm().tampilkan(konten, request, response);
    }

    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { processRequest(req, resp); }
    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { processRequest(req, resp); }
}