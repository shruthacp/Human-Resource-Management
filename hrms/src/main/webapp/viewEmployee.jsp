<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="net.javaguides.hrms.bean.Employee" %>
<%
    Employee emp = (Employee) request.getAttribute("emp");
    String message = (String) request.getAttribute("message");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Employee Master</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f4f4;
            padding: 20px;
        }
        form {
            background: #fff;
            padding: 25px;
            border-radius: 10px;
            max-width: 700px;
            margin: auto;
            box-shadow: 0 0 10px #ccc;
        }
        label {
            display: block;
            margin-top: 10px;
            font-weight: bold;
        }
        input[type="text"],
        input[type="email"],
        input[type="date"],
        select {
            width: 95%;
            padding: 6px;
            margin-top: 5px;
            border-radius: 5px;
            border: 1px solid #ccc;
        }
        input[type="submit"],
        input[type="reset"],
        button {
            margin-top: 15px;
            padding: 8px 15px;
            border: none;
            border-radius: 5px;
            font-weight: bold;
            cursor: pointer;
        }
        input[type="submit"] { background-color: #28a745; color: white; }
        input[type="reset"] { background-color: #ffc107; }
        button { background-color: #dc3545; color: white; }

        .mode-section {
            margin-bottom: 20px;
        }

        .message {
            color: red;
            font-weight: bold;
        }
    </style>

    <script>
        function toggleMode() {
            const mode = document.getElementById("modeSelect").value;
            const form = document.getElementById("employeeForm");

            // Show fetch form in View or Modify
            document.getElementById("fetchSection").style.display = (mode !== "Add") ? "block" : "none";

            // Disable form fields in View
            const inputs = form.querySelectorAll("input, select, textarea");
            inputs.forEach(el => {
                if (el.name !== "mode" && el.name !== "empCode")
                    el.disabled = (mode === "View");
            });

            // Disable submit in View
            document.getElementById("submitBtn").disabled = (mode === "View");

            // Form action
            form.action = (mode === "Add") ? "RegisterEmployeeServlet" : "RegisterEmployeeServlet";
            document.getElementById("modeHidden").value = mode;
        }

        window.onload = toggleMode;
    </script>
</head>
<body>

<form id="fetchForm" method="post" action="FetchEmployeeServlet" class="mode-section" style="text-align: center;">
    <label>Mode:
        <select id="modeSelect" name="mode" onchange="toggleMode()">
            <option value="Add">Add</option>
            <option value="Modify" <%= emp != null ? "selected" : "" %>>Modify</option>
            <option value="View" <%= emp != null ? "selected" : "" %>>View</option>
        </select>
    </label>

    <div id="fetchSection">
        <label>Enter Employee Code:</label>
        <input type="text" name="empCode" value="<%= emp != null ? emp.getEmpCode() : "" %>" required>
        <input type="submit" value="Fetch">
    </div>
</form>

<% if (message != null) { %>
    <div class="message" style="text-align:center;"><%= message %></div>
<% } %>

<form id="employeeForm" method="post" action="RegisterEmployeeServlet">
    <input type="hidden" name="actionType" id="modeHidden" value="Add">
    <label>Emp Code:</label><input type="text" name="empCode" value="<%= emp != null ? emp.getEmpCode() : "" %>" required><br>
    <label>Emp Name:</label><input type="text" name="empName" value="<%= emp != null ? emp.getEmpName() : "" %>"><br>
    <label>DOB:</label><input type="date" name="dob" value="<%= emp != null && emp.getDob() != null ? emp.getDob() : "" %>"><br>
    <label>Address:</label><input type="text" name="address" value="<%= emp != null ? emp.getAddress() : "" %>"><br>
    <label>Email:</label><input type="email" name="email" value="<%= emp != null ? emp.getEmail() : "" %>"><br>
    <label>Contact No:</label><input type="text" name="contactNo" value="<%= emp != null ? emp.getContactNo() : "" %>"><br>
    <label>Emergency Contact:</label><input type="text" name="emergencyContact" value="<%= emp != null ? emp.getEmergencyContact() : "" %>"><br>
    <label>Education:</label><input type="text" name="educationQualification" value="<%= emp != null ? emp.getEducationQualification() : "" %>"><br>
    <label>Department:</label>
    <select name="department">
        <option <%= emp != null && "Accounts".equals(emp.getDepartment()) ? "selected" : "" %>>Accounts</option>
        <option <%= emp != null && "Finance".equals(emp.getDepartment()) ? "selected" : "" %>>Finance</option>
        <option <%= emp != null && "Sales".equals(emp.getDepartment()) ? "selected" : "" %>>Sales</option>
        <option <%= emp != null && "Software".equals(emp.getDepartment()) ? "selected" : "" %>>Software</option>
    </select><br>
    <label>Designation:</label><input type="text" name="designation" value="<%= emp != null ? emp.getDesignation() : "" %>"><br>
    <label>Date of Resign:</label><input type="date" name="dateOfResign" value="<%= emp != null && emp.getDateOfResign() != null ? emp.getDateOfResign() : "" %>"><br>
    <label>Relieving Date:</label><input type="date" name="relievingDate" value="<%= emp != null && emp.getRelievingDate() != null ? emp.getRelievingDate() : "" %>"><br>
    <label>Next Company:</label><input type="text" name="nextCompany" value="<%= emp != null ? emp.getNextCompany() : "" %>"><br>

    <input type="submit" id="submitBtn" value="Save">
    <input type="reset" value="Cancel">
    <button type="button" onclick="window.location.href='index.jsp'">Exit</button>
</form>

</body>
</html>
