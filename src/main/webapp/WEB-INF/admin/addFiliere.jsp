<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Filiere</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f9f9f9;
            padding: 20px;
            margin: 0;
        }
        h1 {
            text-align: center;
            color: #333;
        }
        .container {
            max-width: 600px;
            margin: 20px auto;
            background-color: #fff;
            padding: 20px;
            border-radius: 8px;
            box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
        }
        form {
            margin: 0;
        }
        input, button, select {
            width: 100%;
            padding: 10px;
            margin: 10px 0;
            border: 1px solid #ccc;
            border-radius: 5px;
        }
        button {
            background-color: #007BFF;
            color: white;
            border: none;
            cursor: pointer;
        }
        button:hover {
            background-color: #0056b3;
        }
        .btn-back {
            display: inline-block;
            text-decoration: none;
            padding: 10px 20px;
            background-color: #6c757d;
            color: white;
            border-radius: 5px;
            text-align: center;
            margin-bottom: 20px;
        }
        .btn-back:hover {
            background-color: #5a6268;
        }
    </style>
</head>
<body>

<div class="container">
    <h1>Add Filiere</h1>
    <a href="/minip/admin" class="btn-back">Retour au Admin Panel</a>
    <form method="post">
        <label for="nom">Filiere Name</label>
        <input type="text" id="nom" name="nom" placeholder="Enter filiere name" required>

        <label for="nomChefFiliere">Chef Filiere Name</label>
        <input type="text" id="nomChefFiliere" name="nomChefFiliere" placeholder="Enter chef filiere name" required>

        <label for="capacite">Capacity</label>
        <input type="number" id="capacite" name="capacite" placeholder="Enter capacity" required>

        <label for="idDepart">Department Name</label>
        <select id="idDepart" name="idDepart" required>
            <option value="" disabled selected>Select a Department</option>
            <c:forEach var="departements" items="${departements}">
                <option value="${departements.id}">${departements.nom}</option>
            </c:forEach>
        </select>

        <button type="submit">Add Filiere</button>
    </form>
</div>

</body>
</html>
