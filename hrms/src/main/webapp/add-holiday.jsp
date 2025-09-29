<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add New Holiday</title>
    <style>
        form {
            width: 50%;
            margin: auto;
            margin-top: 50px;
            padding: 20px;
            border: 1px solid #ccc;
            box-shadow: 2px 2px 12px #aaa;
        }
        input, textarea {
            width: 100%;
            padding: 10px;
            margin: 8px 0;
        }
        input[type=submit] {
            background-color: #007bff;
            color: white;
            border: none;
        }
    </style>
</head>
<body>

<h2 style="text-align: center;">Add New Holiday</h2>

<form action="holiday?action=insert" method="post">
    <label for="title">Holiday Title:</label>
    <input type="text" id="title" name="title" required>

    <label for="date">Holiday Date:</label>
    <input type="date" id="date" name="date" required>

    <label for="description">Description:</label>
    <textarea id="description" name="description" rows="4"></textarea>

    <input type="submit" value="Save Holiday">
</form>

</body>
</html>
