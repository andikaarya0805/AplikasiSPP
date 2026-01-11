package com.spp.view;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException; // Ganti ke jakarta
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession; // Ganti ke jakarta

@WebServlet(name = "MainForm", urlPatterns = {"/MainForm"})
public class MainForm extends HttpServlet {

    public void tampilkan(String konten, HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        HttpSession session = request.getSession(true);
        String userName = (String) session.getAttribute("userName");
        if (userName == null) userName = "Admin";

        // TAMPILAN DASHBOARD DEFAULT (JIKA KOSONG)
        if (konten == null || konten.trim().equals("")) {
            konten = "<div class='card'>";
            konten += "  <h2>Dashboard Sekolah IT</h2>";
            konten += "  <p class='text-muted'>Selamat datang, <b>" + userName + "</b>. Sistem siap digunakan.</p>";
            
            // Grid Statistik Sederhana
            konten += "  <div class='stats-row'>";
            konten += "    <div class='stat-box blue'><h3>1,250</h3><p>Total Siswa</p></div>";
            konten += "    <div class='stat-box green'><h3>85%</h3><p>Lunas SPP</p></div>";
            konten += "    <div class='stat-box red'><h3>15%</h3><p>Tunggakan</p></div>";
            konten += "  </div>";
            konten += "</div>";
        }

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html><head><title>Sistem Sekolah IT</title>");
            // Font Roboto untuk kesan IT Professional
            out.println("<link href='https://fonts.googleapis.com/css2?family=Roboto:wght@400;500;700&display=swap' rel='stylesheet'>");
            
            out.println("<style>");
            // --- VARIABEL WARNA SEKOLAH IT ---
            out.println(":root { --sidebar: #1e293b; --active: #334155; --bg: #f1f5f9; --primary: #0f4c81; --text: #334155; }");
            out.println("* { box-sizing: border-box; }");
            out.println("body { font-family: 'Roboto', sans-serif; background: var(--bg); margin: 0; display: flex; height: 100vh; overflow: hidden; }");
            
            // SIDEBAR GELAP
            out.println(".sidebar { width: 260px; background: var(--sidebar); color: #94a3b8; display: flex; flex-direction: column; padding: 20px 0; }");
            out.println(".brand { padding: 0 25px 20px; font-size: 18px; font-weight: 700; color: white; display: flex; align-items: center; gap: 10px; border-bottom: 1px solid #334155; margin-bottom: 20px; }");
            out.println(".menu-label { padding: 10px 25px; font-size: 11px; text-transform: uppercase; letter-spacing: 1px; font-weight: 700; margin-top: 10px; }");
            
            out.println("a { text-decoration: none; color: inherit; display: block; padding: 12px 25px; transition: 0.2s; font-size: 14px; border-left: 3px solid transparent; }");
            out.println("a:hover, a.active { background: var(--active); color: white; border-left-color: #3b82f6; }");
            out.println(".logout { color: #ef4444 !important; margin-top: auto; }");
            out.println(".logout:hover { background: rgba(239, 68, 68, 0.1); border-left-color: #ef4444; }");

            // CONTENT
            out.println(".main { flex: 1; padding: 30px; overflow-y: auto; color: var(--text); }");
            out.println(".header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 30px; }");
            out.println(".user-profile { font-size: 14px; font-weight: 500; }");

            // CARD STYLE (Kotak Putih Bersih)
            out.println(".card { background: white; padding: 30px; border-radius: 10px; box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.1); }");
            out.println(".stats-row { display: grid; grid-template-columns: repeat(3, 1fr); gap: 20px; margin-top: 20px; }");
            out.println(".stat-box { padding: 20px; border-radius: 8px; color: white; }");
            out.println(".blue { background: #3b82f6; } .green { background: #10b981; } .red { background: #ef4444; }");
            out.println("h2 { margin-top: 0; color: #0f172a; }");
            out.println(".text-muted { color: #64748b; }");

            out.println("</style></head><body>");

            // SIDEBAR HTML
            out.println("<div class='sidebar'>");
            out.println("  <div class='brand'>💻 &nbsp; Sekolah IT</div>");
            
            out.println("  <div class='menu-label'>MAIN MENU</div>");
            out.println("  <a href='MainForm' class='active'>Dashboard</a>");
            
            out.println("  <div class='menu-label'>DATA MASTER</div>");
            out.println("  <a href='SiswaController'>Data Siswa</a>");
            out.println("  <a href='KelasController'>Data Kelas</a>"); 
            
            out.println("  <div class='menu-label'>KEUANGAN</div>");
            out.println("  <a href='SppController'>Transaksi SPP</a>");
            
            out.println("  <a href='LoginController?aksi=logout' class='logout'>Logout System</a>");
            out.println("</div>");

            // MAIN HTML
            out.println("<div class='main'>");
            out.println("  <div class='header'>");
            out.println("    <h3>Administrator Panel</h3>");
            out.println("    <div class='user-profile'>Login: " + userName + "</div>");
            out.println("  </div>");
            out.println(   konten);
            out.println("</div>");

            out.println("</body></html>");
        }
    }
    
    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { tampilkan("", req, resp); }
    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { tampilkan("", req, resp); }
}
