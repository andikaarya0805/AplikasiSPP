<%-- 
    Document   : index
    Created on : Jan 11, 2026, 8:27:11 PM
    Author     : andik
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="id">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - Portal SPP Sekolah IT</title>
    <link href="https://fonts.googleapis.com/css2?family=Roboto:wght@300;400;500;700&display=swap" rel="stylesheet">
    <style>
        /* --- RESET & BASE --- */
        * { margin: 0; padding: 0; box-sizing: border-box; font-family: 'Roboto', sans-serif; }
        
        body {
            background-color: #f4f6f9;
            background-image: linear-gradient(135deg, #eef2f3 0%, #8e9eab 100%); /* Gradient halus */
            display: flex; justify-content: center; align-items: center; min-height: 100vh;
            color: #333;
        }

        /* --- CONTAINER CARD --- */
        .login-card {
            background: #ffffff;
            width: 400px;
            padding: 50px 40px;
            border-radius: 12px;
            box-shadow: 0 15px 35px rgba(0, 0, 0, 0.1);
            text-align: center;
            border-top: 5px solid #0f4c81; /* Aksen Biru IT */
            animation: fadeIn 0.6s ease-out;
        }

        /* --- LOGO / ICON --- */
        .school-logo {
            width: 80px;
            margin-bottom: 20px;
            opacity: 0.9;
        }

        h2 { color: #0f4c81; margin-bottom: 5px; font-weight: 700; font-size: 24px; }
        p.subtitle { font-size: 14px; color: #666; margin-bottom: 30px; font-weight: 300; }

        /* --- FORM INPUT --- */
        .input-group { margin-bottom: 20px; text-align: left; position: relative; }
        .input-group label { 
            display: block; font-size: 12px; font-weight: 600; margin-bottom: 8px; 
            color: #555; text-transform: uppercase; letter-spacing: 0.5px;
        }
        
        .input-field {
            width: 100%;
            padding: 12px 15px;
            border: 1px solid #ddd;
            border-radius: 6px;
            font-size: 15px;
            transition: all 0.3s;
            background: #f9f9f9;
            color: #333;
        }

        .input-field:focus {
            border-color: #0f4c81;
            background: #fff;
            outline: none;
            box-shadow: 0 0 0 3px rgba(15, 76, 129, 0.1);
        }

        /* --- BUTTON --- */
        .btn-login {
            width: 100%;
            padding: 14px;
            margin-top: 10px;
            background: #0f4c81;
            color: #ffffff;
            border: none;
            border-radius: 6px;
            font-weight: 500;
            font-size: 16px;
            cursor: pointer;
            transition: all 0.3s ease;
            text-transform: uppercase;
            letter-spacing: 1px;
        }

        .btn-login:hover {
            background: #093357;
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(15, 76, 129, 0.3);
        }

        /* --- ERROR MESSAGE --- */
        .error-msg {
            color: #d63031;
            background: #ffecec;
            padding: 12px;
            border-radius: 6px;
            font-size: 13px;
            margin-bottom: 20px;
            border: 1px solid #ffcccc;
            display: flex; align-items: center; justify-content: center; gap: 8px;
        }

        /* --- ANIMATIONS --- */
        @keyframes fadeIn {
            0% { opacity: 0; transform: translateY(20px); }
            100% { opacity: 1; transform: translateY(0); }
        }
    </style>
</head>
<body>

    <div class="login-card">
        <img src="https://cdn-icons-png.flaticon.com/512/3135/3135715.png" alt="School Logo" class="school-logo">
        
        <h2>Portal SPP</h2>
        <p class="subtitle">Sistem Pembayaran Sekolah IT</p>

        <% 
            String msg = request.getParameter("pesan");
            if(msg != null) { 
        %>
            <div class="error-msg">⚠️ <%= msg %></div>
        <% } %>

        <form action="LoginController" method="POST">
            <div class="input-group">
                <label for="username">Username</label>
                <input type="text" id="username" name="username" class="input-field" placeholder="Masukan ID Pengguna" required autocomplete="off">
            </div>
            <div class="input-group">
                <label for="password">Password</label>
                <input type="password" id="password" name="password" class="input-field" placeholder="Masukan Kata Sandi" required>
            </div>
            <button type="submit" class="btn-login">Masuk Sistem</button>
        </form>
    </div>

</body>
</html>