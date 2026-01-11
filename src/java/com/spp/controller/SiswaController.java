package com.spp.controller;

import com.spp.model.Siswa;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException; // Ganti ke jakarta
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "SiswaController", urlPatterns = {"/SiswaController"})
public class SiswaController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        if (request.getSession().getAttribute("sudah_login") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Siswa model = new Siswa();
        String aksi = request.getParameter("aksi");
        String pesan = "";

        if ("simpan".equals(aksi)) {
            String nis = request.getParameter("nis");
            String nama = request.getParameter("nama");
            String kelas = request.getParameter("kelas");
            if (model.simpan(nis, nama, kelas)) {
                pesan = "Sukses Menambah Siswa!";
            } else {
                pesan = "Gagal: " + model.getPesan();
            }
        }
        else if ("edit".equals(aksi)) {
            String nisEdit = request.getParameter("nis");
            if (model.cari(nisEdit)) {
                request.setAttribute("siswaEdit", model);
            }
        }
        else if ("update".equals(aksi)) {
            String nis = request.getParameter("nis");
            String nama = request.getParameter("nama");
            String kelas = request.getParameter("kelas");
            if (model.update(nis, nama, kelas)) {
                pesan = "Data Diperbarui!";
            } else {
                pesan = "Gagal Update!";
            }
        }
        else if ("hapus".equals(aksi)) {
            String nis = request.getParameter("nis");
            if (model.hapus(nis)) {
                pesan = "Data Dihapus!";
            }
        }

        List<Siswa> listSiswa = model.getAll();
        request.setAttribute("listSiswa", listSiswa);
        request.setAttribute("pesan", pesan);

        request.getRequestDispatcher("siswa.jsp").forward(request, response);
    }

    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { processRequest(req, resp); }
    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { processRequest(req, resp); }
}