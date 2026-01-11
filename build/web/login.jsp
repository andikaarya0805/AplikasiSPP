<%-- 
    Document   : login
    Created on : Jan 11, 2026, 8:27:49 PM
    Author     : andik
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="id">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login SPP - Pika Mode</title>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;700&display=swap" rel="stylesheet">
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; font-family: 'Poppins', sans-serif; }
        
        body {
            background-color: #fff9c4; /* Kuning muda soft */
            background-image: radial-gradient(#fbc02d 15%, transparent 16%), radial-gradient(#fbc02d 15%, transparent 16%);
            background-size: 60px 60px;
            background-position: 0 0, 30px 30px;
            display: flex; justify-content: center; align-items: center; min-height: 100vh;
        }

        .login-card {
            background: rgba(255, 255, 255, 0.9);
            width: 360px;
            padding: 40px 30px;
            border-radius: 25px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.1);
            text-align: center;
            border: 4px solid #fff;
            position: relative;
            animation: bounceIn 0.8s;
        }

        /* GIF Pikachu Lari */
        .pika-run {
            width: 150px;
            margin-bottom: -10px;
            display: block;
            margin-left: auto;
            margin-right: auto;
        }

        h2 { color: #f9a825; font-weight: 800; text-transform: uppercase; margin-top: 10px; }
        p { color: #777; font-size: 13px; margin-bottom: 20px; }

        .input-box { margin-bottom: 15px; }
        .input-box input {
            width: 100%; padding: 12px 20px;
            border: 2px solid #eee; border-radius: 50px;
            outline: none; transition: 0.3s;
        }
        .input-box input:focus { border-color: #fbc02d; box-shadow: 0 0 0 4px rgba(251, 192, 45, 0.2); }

        .btn-login {
            width: 100%; padding: 12px;
            background: #fbc02d; color: white;
            border: none; border-radius: 50px;
            font-weight: bold; font-size: 16px;
            cursor: pointer; transition: 0.3s;
            box-shadow: 0 4px 15px rgba(251, 192, 45, 0.4);
        }
        .btn-login:hover { transform: scale(1.05); background: #f9a825; }

        .error { color: red; font-size: 12px; margin-bottom: 10px; }

        @keyframes bounceIn { 0% { transform: scale(0.5); opacity: 0; } 100% { transform: scale(1); opacity: 1; } }
    </style>
</head>
<body>

    <div class="login-card">
       <img src="https://upload.wikimedia.org/wikipedia/en/a/a6/Pok%C3%A9mon_Pikachu_art.png" class="pika-run" alt="Pikachu" width="120">
        
        <h2>Login Petugas</h2>
        <p>Silakan masuk untuk memulai!</p>

        <% String msg = request.getParameter("pesan"); if(msg!=null){ %>
            <div class="error">⚡ <%= msg %></div>
        <% } %>

        <form action="LoginController" method="POST">
            <div class="input-box"><input type="text" name="username" placeholder="Username..." required></div>
            <div class="input-box"><input type="password" name="password" placeholder="Password..." required></div>
            <button type="submit" class="btn-login">MASUK</button>
        </form>
    </div>

</body>
</html>