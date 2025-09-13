<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Admin Panel</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 0;
            background-color: #f9f9f9;
        }
        header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 15px 30px;
            background-color: #007BFF;
            color: white;
        }
        header img {
            max-height: 50px;
        }
        header div {
            display: flex;
            gap: 10px;
        }
        a.button {
            text-decoration: none;
            padding: 10px 20px;
            background-color: #0056b3;
            color: white;
            border: none;
            border-radius: 4px;
            text-align: center;
            display: inline-block;
            font-size: 14px;
            cursor: pointer;
            transition: background-color 0.3s;
        }
        a.button:hover {
            background-color: #003f80;
        }
        .content {
            padding: 30px;
            text-align: center;
        }
        .content a.button {
            margin: 10px;
        }
    </style>
</head>
<body>

<header>
    <img alt="Logo" src="https://png.pngtree.com/png-clipart/20190611/original/pngtree-wolf-logo-png-image_2306634.jpg">
    <div>
        <a href="<%= request.getContextPath() %>/logout" class="button" id="logout">Logout</a>
    </div>
</header>

<div class="content">
    <a href="<%= request.getContextPath() %>/admin/departements" class="button">Gérer les départements</a>
    <a href="<%= request.getContextPath() %>/admin/addFiliere" class="button">Ajouter une filière</a>
</div>

</body>
</html>
