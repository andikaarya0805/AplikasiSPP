<%-- 
    Document   : siswa
    Created on : Jan 11, 2026, 8:28:08 PM
    Author     : andik
--%>

<%@page import="java.util.List"%>
<%@page import="com.spp.model.Siswa"%> <%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Data Siswa - Sekolah IT</title>
    <link href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;500;700&display=swap" rel="stylesheet">
    <style>
        :root { --sidebar: #1e293b; --bg: #f1f5f9; --primary: #3b82f6; }
        body { font-family: 'Roboto', sans-serif; background: var(--bg); margin: 0; display: flex; height: 100vh; overflow: hidden; }
        
        /* SIDEBAR (Sama dengan Main) */
        .sidebar { width: 260px; background: var(--sidebar); color: #94a3b8; padding: 20px 0; display: flex; flex-direction: column; }
        .brand { padding: 0 25px 20px; font-size: 18px; font-weight: 700; color: white; border-bottom: 1px solid #334155; margin-bottom: 20px; }
        .menu-label { padding: 10px 25px; font-size: 11px; font-weight: 700; margin-top: 10px; color: #64748b; }
        a.menu-link { text-decoration: none; color: inherit; display: block; padding: 12px 25px; font-size: 14px; border-left: 3px solid transparent; }
        a.menu-link:hover, a.menu-link.active { background: #334155; color: white; border-left-color: #3b82f6; }
        
        /* CONTENT */
        .main { flex: 1; padding: 30px; overflow-y: auto; }
        
        /* CARD STYLE */
        .card { background: white; padding: 30px; border-radius: 12px; box-shadow: 0 4px 6px -1px rgba(0,0,0,0.1); }
        .header-title { margin: 0 0 20px 0; color: #0f172a; font-size: 24px; display: flex; justify-content: space-between; align-items: center; }
        
        /* FORM INPUT MODERN */
        .form-row { display: flex; gap: 15px; background: #f8fafc; padding: 20px; border-radius: 8px; border: 1px dashed #cbd5e1; margin-bottom: 25px; }
        .input-group { flex: 1; }
        input, select { width: 100%; padding: 10px 15px; border: 1px solid #cbd5e1; border-radius: 6px; outline: none; margin-top: 5px; }
        input:focus { border-color: var(--primary); box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1); }
        label { font-size: 12px; font-weight: 700; color: #64748b; text-transform: uppercase; }

        /* BUTTONS */
        .btn { padding: 10px 20px; border: none; border-radius: 6px; font-weight: 600; cursor: pointer; text-decoration: none; font-size: 13px; display: inline-block; }
        .btn-add { background: #10b981; color: white; } /* Hijau Tambah */
        .btn-add:hover { background: #059669; }
        
        .btn-edit { background: #3b82f6; color: white; padding: 5px 10px; border-radius: 4px; }
        .btn-delete { background: #ef4444; color: white; padding: 5px 10px; border-radius: 4px; margin-left: 5px; }

        /* TABLE CLEAN */
        table { width: 100%; border-collapse: collapse; margin-top: 10px; }
        th { text-align: left; padding: 15px; background: #f1f5f9; color: #475569; font-size: 13px; text-transform: uppercase; font-weight: 700; }
        td { padding: 15px; border-bottom: 1px solid #e2e8f0; color: #334155; font-size: 14px; }
        tr:hover { background: #f8fafc; }
        
        .msg { padding: 10px; background: #dbeafe; color: #1e40af; border-radius: 6px; margin-bottom: 15px; font-size: 13px; }
    </style>
</head>
<body>

<div class="sidebar">
    <div class="brand">💻 &nbsp; Sekolah IT</div>
    <div class="menu-label">MAIN MENU</div>
    <a href="MainForm" class="menu-link">Dashboard</a>
    <div class="menu-label">DATA MASTER</div>
    <a href="SiswaController" class="menu-link active">Data Siswa</a>
    <a href="KelasController" class="menu-link">Data Kelas</a>
    <div class="menu-label">KEUANGAN</div>
    <a href="SppController" class="menu-link">Transaksi SPP</a>
    <a href="LoginController?aksi=logout" class="menu-link" style="margin-top:auto; color:#ef4444;">Logout</a>
</div>

<div class="main">
    <div class="card">
        <div class="header-title">
            <span>🎓 Data Siswa</span>
        </div>

        <% String pesan = (String) request.getAttribute("pesan"); 
           if(pesan != null) { %><div class="msg"><%= pesan %></div><% } %>

        <% 
            Siswa edit = (Siswa) request.getAttribute("dataEdit");
            boolean isEdit = (edit != null);
        %>

        <form action="SiswaController" method="POST">
            <input type="hidden" name="aksi" value="<%= isEdit ? "update" : "simpan" %>">
            
            <div class="form-row">
                <div class="input-group">
                    <label>NIS</label>
                    <input type="text" name="nis" value="<%= isEdit ? edit.getNis() : "" %>" required <%= isEdit ? "readonly" : "" %>>
                </div>
                <div class="input-group">
                    <label>Nama Lengkap</label>
                    <input type="text" name="nama" value="<%= isEdit ? edit.getNama() : "" %>" required>
                </div>
                <div class="input-group">
                    <label>Kelas</label>
                    <input type="text" name="kelas" value="<%= isEdit ? edit.getKelas() : "" %>" required placeholder="Contoh: X RPL 1">
                </div>
                <div class="input-group" style="flex:0.5; display:flex; align-items:flex-end;">
                    <button type="submit" class="btn btn-add">
                        <%= isEdit ? "Simpan Perubahan" : "+ Tambah Siswa" %>
                    </button>
                    <% if(isEdit) { %> 
                        <a href="SiswaController" class="btn" style="background:#94a3b8; color:white; margin-left:10px;">Batal</a> 
                    <% } %>
                </div>
            </div>
        </form>

        <table>
            <thead>
                <tr>
                    <th>NIS</th>
                    <th>Nama Siswa</th>
                    <th>Kelas</th>
                    <th width="150">Aksi</th>
                </tr>
            </thead>
            <tbody>
                <% 
                    List<Siswa> list = (List<Siswa>) request.getAttribute("listSiswa");
                    if(list != null && !list.isEmpty()) {
                        for(Siswa s : list) {
                %>
                <tr>
                    <td><b><%= s.getNis() %></b></td>
                    <td><%= s.getNama() %></td>
                    <td><span style="background:#e0f2fe; color:#0369a1; padding:2px 8px; border-radius:4px; font-size:12px;"><%= s.getKelas() %></span></td>
                    <td>
                        <a href="SiswaController?aksi=edit&nis=<%= s.getNis() %>" class="btn-edit">Edit</a>
                        <a href="SiswaController?aksi=hapus&nis=<%= s.getNis() %>" class="btn-delete" onclick="return confirm('Hapus siswa ini?')">Hapus</a>
                    </td>
                </tr>
                <% } } else { %>
                    <tr><td colspan="4" align="center">Data kosong.</td></tr>
                <% } %>
            </tbody>
        </table>
    </div>
</div>

</body>
</html>