<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Department</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 20px;
            background-color: #f9f9f9;
        }
        header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            background-color: #007BFF;
            color: white;
            padding: 10px 20px;
        }
        header a {
            color: white;
            text-decoration: none;
            font-weight: bold;
        }
        form {
            max-width: 600px;
            margin: 40px auto;
            padding: 20px;
            background: white;
            border-radius: 8px;
            box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
        }
        input, textarea, button {
            width: 100%;
            padding: 10px;
            margin: 10px 0;
            border: 1px solid #ccc;
            border-radius: 5px;
        }
        textarea {
            resize: none;
        }
        button {
            background-color: #007BFF;
            color: white;
            border: none;
            cursor: pointer;
            font-size: 16px;
        }
        button:hover {
            background-color: #0056b3;
        }
        .back-link {
            display:block;
            margin-bottom: 20px;
            text-decoration: none;
            color: #007BFF;
            font-size: 14px;
        }
        .back-link:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>

<header>
    <h1>Edit Department</h1>
    <a href="/tp2jee/admin">Admin Panel</a>
</header>

<form method="post" action="/tp2jee/admin/editDepartment">
    <a href="/tp2jee/admin" class="back-link">← Back to Admin Panel</a>

    <label for="nom">Department Name</label>
    <input type="text" id="nom" name="nom" value="${department.nom}" placeholder="Enter department name" required>

    <label for="description">Description</label>
    <textarea id="description" name="description" placeholder="Enter department description" rows="4" required>${department.description}</textarea>

    <button type="submit">Save Changes</button>
</form>

</body>
</html>
