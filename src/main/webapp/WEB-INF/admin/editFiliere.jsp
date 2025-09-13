<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Filière</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            padding: 20px;
        }
        form {
            max-width: 500px;
            margin: auto;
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
            margin-bottom: 20px;
            padding: 10px 20px;
            background-color: #6c757d;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }
        .btn-back:hover {
            background-color: #5a6268;
        }
        .error {
            color: red;
            font-weight: bold;
            margin-bottom: 20px;
        }
    </style>
</head>
<body>

<h1>Edit Filière</h1>
<a href="/tp2jee/admin" class="btn-back">Retour au admin panel</a>

<c:if test="${not empty errorMessage}">
    <div class="error">${errorMessage}</div>
</c:if>

<form method="post" action="editFiliere">
    <!-- Hidden input to pass Filière ID -->
    <input type="hidden" name="id" value="${filiere.id}">
    
    <label for="nom">Filière Name</label>
    <input type="text" id="nom" name="nom" value="${filiere.nom}" placeholder="Enter filière name" aria-label="Filière Name" required>

    <label for="nomChefFiliere">Chef Filière Name</label>
    <input type="text" id="nomChefFiliere" name="nomChefFiliere" value="${filiere.nomChefFiliere}" placeholder="Enter chef filière name" aria-label="Chef Filière Name" required>

    <label for="capacite">Capacity</label>
    <input type="number" id="capacite" name="capacite" value="${filiere.capacite}" placeholder="Enter capacity" aria-label="Capacity" required>

    <label for="idDepart">Department</label>
    <select id="idDepart" name="idDepart" aria-label="Department Selection" required>
        <option value="" disabled>Select a Department</option>
        <c:forEach var="departement" items="${departements}">
            <option value="${departement.id}" ${departement.id == filiere.departement.id ? 'selected' : ''}>
                ${departement.nom}
            </option>
        </c:forEach>
    </select>

    <button type="submit" aria-label="Save Changes">Save Changes</button>
</form>

</body>
</html>
