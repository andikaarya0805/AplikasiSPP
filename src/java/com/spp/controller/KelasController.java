package com.spp.controller;

import com.spp.model.Kelas;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException; // Ganti ke jakarta
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "KelasController", urlPatterns = {"/KelasController"})
public class KelasController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // --- BYPASS LOGIN TESTING ---
        if (request.getSession().getAttribute("userName") == null) {
            request.getSession().setAttribute("userName", "Admin (Test Mode)");
        }

        Kelas model = new Kelas();
        String aksi = request.getParameter("aksi");
        String pesan = "";

        // LOGIKA CRUD
        if ("simpan".equals(aksi)) {
            String nama = request.getParameter("nama_kelas");
            String jur = request.getParameter("jurusan");
            if (model.simpan(nama, jur)) {
                pesan = "Data Kelas Tersimpan!";
            } else {
                pesan = "Gagal: " + model.getPesan();
            }
        } 
        else if ("edit".equals(aksi)) {
            String id = request.getParameter("id");
            if (model.cari(id)) {
                request.setAttribute("dataEdit", model);
            }
        } 
        else if ("update".equals(aksi)) {
            String id = request.getParameter("id");
            String nama = request.getParameter("nama_kelas");
            String jur = request.getParameter("jurusan");
            if (model.update(id, nama, jur)) {
                pesan = "Data Kelas Diperbarui!";
            } else {
                pesan = "Gagal Update: " + model.getPesan();
            }
        } 
        else if ("hapus".equals(aksi)) {
            String id = request.getParameter("id");
            if (model.hapus(id)) {
                pesan = "Data Kelas Dihapus!";
            } else {
                pesan = "Gagal Hapus: " + model.getPesan();
            }
        }

        List<Kelas> listKelas = model.getAll();
        request.setAttribute("listKelas", listKelas);
        request.setAttribute("pesan", pesan);

        request.getRequestDispatcher("kelas.jsp").forward(request, response);
    }

    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { processRequest(req, resp); }
    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { processRequest(req, resp); }
}