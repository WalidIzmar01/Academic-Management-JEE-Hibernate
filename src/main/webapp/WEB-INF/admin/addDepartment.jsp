<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Department</title>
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
        input, textarea, button {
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
        .filieres-container {
            margin-top: 20px;
        }
        .filiere-checkbox {
            display: flex;
            align-items: center;
            margin-bottom: 10px;
        }
        .filiere-checkbox input {
            margin-right: 10px;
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
    <h1>Add Department</h1>
    <a href="/minip/admin" class="btn-back">Retour au Admin Panel</a>
    <form method="post">
        <label for="nom">Department Name</label>
        <input type="text" id="nom" name="nom" placeholder="Enter department name" required>

        <label for="description">Description</label>
        <textarea id="description" name="description" placeholder="Enter department description" rows="4" required></textarea>

        <div class="filieres-container">
            <h3>Select Filières</h3>
            <c:forEach var="filiere" items="${filieres}">
                <div class="filiere-checkbox">
                    <input type="checkbox" id="filiere-${filiere.id}" name="filieres" value="${filiere.id}">
                    <label for="filiere-${filiere.id}">${filiere.nom}</label>
                </div>
            </c:forEach>
        </div>

        <button type="submit">Submit</button>
    </form>
</div>

</body>
</html>
