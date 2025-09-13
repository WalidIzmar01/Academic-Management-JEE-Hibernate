<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Departments</title>
    <style>
        table {
            border-collapse: collapse;
            width: 100%;
            margin-top:30px
        }
        th, td {
            border: 1px solid #ddd;
            padding: 20px;
        }
        th {
            background-color: #f4f4f4;
            text-align: left;
        }
        .btn {
            padding: 8px 16px;
            margin: 20px;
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
        .btn-link {
            background-color: #28a745;
        }
        .btn-link:hover {
            background-color: #1e7e34;
        }
    </style>
</head>
<body>

<div>
    <h1>List of Departments</h1>
    <a class="btn" href="<%= request.getContextPath() %>/admin/addDepartment">Add a department</a>
     <a href="/minip/admin" class="btn">Retour au admin panel</a>

  
</div>

<table>
    <thead>
        <tr>
            <th>Department Name <p>The value of i is: ${as}</p></th>
            <th>Description</th>
            <th>Number of Filiere</th>
            <th>View Filieres</th>
            <th>Edit</th>
            <th>Delete</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="department" items="${departements}">
            <tr>
                <td>${department.nom}</td>
                <td>${department.description}</td>
                <td>${department.filieres.size()}</td>
                <td>
                    <!-- Link to display filieres -->
                    <a href="<%= request.getContextPath() %>/admin/filieres?departmentId=${department.id}" class="btn btn-link">View Filieres</a>
                </td>
                <td>
                     <a href="<%= request.getContextPath() %>/admin/editDepartment?id=${department.id}" class="btn">Edit</a>
                </td>
                <td>
                   <a href="<%= request.getContextPath() %>/admin/deleteDepartment?id=${department.id}" class="btn btn-delete">delete</a>
                </td>
            </tr>
        </c:forEach>
    </tbody>
</table>

</body>
</html>
