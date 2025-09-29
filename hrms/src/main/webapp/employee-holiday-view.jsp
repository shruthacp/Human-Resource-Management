<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ page session="true" %>

<%
    String empCode = (String) session.getAttribute("emp_code");
    if (empCode == null) {
        response.sendRedirect("employee_login.jsp");
        return;
    }

    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Holiday List</title>

    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background-color: #f1f8f4; /* Light greenish background */
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        .page-container {
            width: 70%;
            margin: auto;
            background: white;
            padding: 20px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            margin-top: 30px;
            margin-bottom: 30px;
        }

        .table {
            margin-top: 20px;
            background: white;
            border-radius: 10px;
            overflow: hidden;
        }

        .table th, .table td {
            vertical-align: middle;
            text-align: center;
        }

        h2 {
            font-weight: bold;
            text-align: center;
            margin-bottom: 30px;
            /* Green color for heading */
        }

        .table-blue {
            background-color: #b0e0e6; /* Powder Blue background for header */
            color: #ffffff; /* White text */
        }

        .table-blue th {
            background-color: #b0e0e6;
        }

        .table-hover tbody tr:hover {
            background-color: #a9dfbf; /* Light green hover effect */
        }

        .table-striped tbody tr:nth-of-type(odd) {
            background-color: #d5f0e4; /* Light greenish stripe */
        }

        .form-select {
            min-width: 150px;
        }
    </style>
</head>
<body>

<div class="page-container">

    <h2>Holiday Calendar</h2>

    <table class="table table-bordered table-hover table-striped" id="holidayTable">
        <thead class="table-blue">
            <tr>
                <th>ID</th>
                <th>Title</th>
                <th>Date</th>
                <th>Description</th>
            </tr>
        </thead>
        <tbody>
            <%
                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hrms", "root", "Mysql@01");

                    String sql = "SELECT * FROM holidays ORDER BY date ASC";
                    ps = con.prepareStatement(sql);
                    rs = ps.executeQuery();

                    boolean hasData = false;
                    while (rs.next()) {
                        hasData = true;
            %>
                        <tr>
                            <td><%= rs.getInt("id") %></td>
                            <td><%= rs.getString("title") %></td>
                            <td><%= rs.getDate("date") %></td>
                            <td><%= rs.getString("description") %></td>
                        </tr>
            <%
                    }
                    if (!hasData) {
            %>
                        <tr>
                            <td colspan="4">No holidays available</td>
                        </tr>
            <%
                    }
                } catch (Exception e) {
                    out.println("<tr><td colspan='4'>Error: " + e.getMessage() + "</td></tr>");
                } finally {
                    try { if (rs != null) rs.close(); } catch (Exception e) {}
                    try { if (ps != null) ps.close(); } catch (Exception e) {}
                    try { if (con != null) con.close(); } catch (Exception e) {}
                }
            %>
        </tbody>
    </table>

</div>

<!-- Bootstrap 5 JS Bundle -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
