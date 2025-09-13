<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Filières du Département</title>
    <style>
        /* Styles similaires à la page des départements */
        table {
            border-collapse: collapse;
            width: 100%;
        }
        th, td {
            border: 1px solid #ddd;
            padding: 8px;
        }
        th {
            background-color: #f4f4f4;
            text-align: left;
        }
        .btn {
            padding: 8px 16px;
            margin: 15px;
            background-color: #007BFF;
            color: white;
            text-decoration: none;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
        .btn:hover {
            background-color: #0056b3;
        }
        .btn-delete {
            background-color: #dc3545;
        }
        .btn-delete:hover {
            background-color: #a71d2a;
        }
        .jsp
        {
        margin:20px;
        }
    </style>
</head>
<body>

<div class="jsp">
    <h1>Liste des Filières pour le Département : ${departement.nom}</h1>
       <c:if test="${not empty errorMessage}">
        <p style="color: red;">${errorMessage}</p>
    </c:if>
    <a href="departements" class="btn">Retour aux Départements</a>
</div>

<table>
    <thead>
        <tr>
            <th>ID</th>
            <th>Nom</th>
            <th>Nom du Chef de Filière</th>
            <th>Capacité</th>
            <th>ID Département</th>
            <th>Actions</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="filiere" items="${filieres}">
            <tr>
                <td>${filiere.id}</td>
                <td>${filiere.nom}</td>
                <td>${filiere.nomChefFiliere}</td>
                <td>${filiere.capacite}</td>
              
                <td>
                    <a class="btn" href="editFiliere?id=${filiere.id}">Éditer </a>
                       <a class="btn btn-delete" href="deleteFiliere?id=${filiere.id}">Suppimer </a>
                </td>
            </tr>
        </c:forEach>
    </tbody>
</table>

</body>
</html>
