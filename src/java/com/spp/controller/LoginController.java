package com.spp.controller;

import com.spp.model.Admin;
import java.io.IOException;
import jakarta.servlet.ServletException; // Ganti ke jakarta
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "LoginController", urlPatterns = {"/LoginController"})
public class LoginController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String aksi = request.getParameter("aksi");
        String u = request.getParameter("username");
        String p = request.getParameter("password");

        // LOGOUT
        if (aksi != null && aksi.equals("logout")) {
            request.getSession().invalidate();
            response.sendRedirect("login.jsp");
            return;
        }

        // LOGIN
        Admin model = new Admin();
        boolean sukses = model.login(u, p);

        if (sukses) {
            HttpSession session = request.getSession();
            session.setAttribute("sudah_login", true);
            session.setAttribute("user", u);
            response.sendRedirect("SppController");
        } else {
            response.sendRedirect("login.jsp?pesan=Username atau Password Salah!");
        }
    }

    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { processRequest(req, resp); }
    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { processRequest(req, resp); }
}