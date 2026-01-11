<%-- 
    Document   : kelas
    Created on : Jan 11, 2026, 8:27:34 PM
    Author     : andik
--%>

<%@page import="java.util.List"%>
<%@page import="com.spp.model.Kelas"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Kelola Data Kelas</title>
    <link href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;500;700&display=swap" rel="stylesheet">
    <style>
        /* Desain Clean Sekolah IT */
        body { font-family: 'Roboto', sans-serif; background: #f1f5f9; margin: 0; display: flex; height: 100vh; }
        
        /* SIDEBAR GELAP */
        .sidebar { width: 250px; background: #1e293b; color: #94a3b8; display: flex; flex-direction: column; padding: 20px 0; }
        .brand { color: white; padding: 0 25px 20px; font-weight: bold; border-bottom: 1px solid #334155; margin-bottom: 20px; }
        .menu-link { padding: 12px 25px; color: inherit; text-decoration: none; display: block; border-left: 3px solid transparent; font-size: 14px; }
        .menu-link:hover, .active { background: #334155; color: white; border-left-color: #3b82f6; }
        
        /* KONTEN UTAMA */
        .main { flex: 1; padding: 30px; overflow-y: auto; }
        .card { background: white; padding: 30px; border-radius: 10px; box-shadow: 0 4px 10px rgba(0,0,0,0.05); }
        h2 { margin-top: 0; color: #0f172a; border-bottom: 2px solid #f1f5f9; padding-bottom: 10px; }
        
        /* FORM INPUT */
        .form-container { background: #fff7ed; padding: 20px; border-radius: 8px; border: 1px dashed #fdba74; margin-bottom: 20px; display: flex; gap: 15px; align-items: flex-end; }
        .input-group { flex: 1; }
        label { font-size: 12px; font-weight: bold; color: #64748b; display: block; margin-bottom: 5px; text-transform: uppercase; }
        input { width: 100%; padding: 10px; border: 1px solid #cbd5e1; border-radius: 5px; box-sizing: border-box; }
        
        /* TOMBOL */
        .btn { padding: 10px 20px; border: none; border-radius: 5px; cursor: pointer; color: white; font-weight: bold; }
        .btn-add { background: #f97316; } .btn-add:hover { background: #ea580c; }
        .btn-edit { background: #3b82f6; padding: 5px 10px; font-size: 12px; text-decoration: none; border-radius: 3px; }
        .btn-del { background: #ef4444; padding: 5px 10px; font-size: 12px; text-decoration: none; border-radius: 3px; margin-left: 5px; }
        
        /* TABEL */
        table { width: 100%; border-collapse: collapse; margin-top: 10px; }
        th { text-align: left; padding: 12px; background: #f8fafc; color: #475569; font-size: 13px; text-transform: uppercase; }
        td { padding: 12px; border-bottom: 1px solid #e2e8f0; color: #334155; }
        tr:hover { background: #f8fafc; }
        
        .msg { background: #dbeafe; color: #1e40af; padding: 10px; margin-bottom: 15px; border-radius: 5px; }
    </style>
</head>
<body>

    <div class="sidebar">
        <div class="brand">💻 Sekolah IT</div>
        <div style="padding: 10px 25px; font-size: 11px; font-weight: bold;">MENU</div>
        <a href="MainForm" class="menu-link">Dashboard</a>
        <a href="SiswaController" class="menu-link">Data Siswa</a>
        <a href="KelasController" class="menu-link active">Data Kelas</a>
        <a href="SppController" class="menu-link">Transaksi SPP</a>
    </div>

    <div class="main">
        <div class="card">
            <h2>🏫 Manajemen Data Kelas</h2>

            <% String msg = (String) request.getAttribute("pesan"); 
               if(msg != null && !msg.isEmpty()) { %>
               <div class="msg"><%= msg %></div>
            <% } %>

            <% 
                Kelas edit = (Kelas) request.getAttribute("dataEdit");
                boolean isEdit = (edit != null);
            %>
            <form action="KelasController" method="POST" class="form-container">
                <input type="hidden" name="aksi" value="<%= isEdit ? "update" : "simpan" %>">
                <% if(isEdit) { %> <input type="hidden" name="id" value="<%= edit.getId() %>"> <% } %>

                <div class="input-group">
                    <label>Nama Kelas</label>
                    <input type="text" name="nama_kelas" value="<%= isEdit ? edit.getNamaKelas() : "" %>" required placeholder="Contoh: X RPL 1">
                </div>
                <div class="input-group">
                    <label>Jurusan</label>
                    <input type="text" name="jurusan" value="<%= isEdit ? edit.getJurusan() : "" %>" required placeholder="Contoh: Rekayasa Perangkat Lunak">
                </div>
                <div>
                    <button type="submit" class="btn btn-add"><%= isEdit ? "Simpan Perubahan" : "+ Tambah Kelas" %></button>
                    <% if(isEdit) { %> <a href="KelasController" class="btn" style="background:#94a3b8; text-decoration:none;">Batal</a> <% } %>
                </div>
            </form>

            <table>
                <thead>
                    <tr>
                        <th width="50">ID</th>
                        <th>Nama Kelas</th>
                        <th>Jurusan</th>
                        <th width="150">Aksi</th>
                    </tr>
                </thead>
                <tbody>
                    <% 
                        List<Kelas> list = (List<Kelas>) request.getAttribute("listKelas");
                        if(list != null && !list.isEmpty()) {
                            for(Kelas k : list) {
                    %>
                    <tr>
                        <td><%= k.getId() %></td>
                        <td><b><%= k.getNamaKelas() %></b></td>
                        <td><%= k.getJurusan() %></td>
                        <td>
                            <a href="KelasController?aksi=edit&id=<%= k.getId() %>" class="btn-edit">Edit</a>
                            <a href="KelasController?aksi=hapus&id=<%= k.getId() %>" class="btn-del" onclick="return confirm('Yakin hapus?')">Hapus</a>
                        </td>
                    </tr>
                    <% } } else { %>
                    <tr><td colspan="4" align="center" style="padding:20px;">Belum ada data kelas. Silakan tambah data baru.</td></tr>
                    <% } %>
                </tbody>
            </table>
        </div>
    </div>

</body>
</html>