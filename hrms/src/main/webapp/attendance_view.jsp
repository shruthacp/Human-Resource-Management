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
    <title>Attendance History</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background-color: #f1f8f4;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        .page-container {
            width: 75%;
            margin: auto;
            background: white;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 8px 24px rgba(0, 0, 0, 0.1);
            margin-top: 40px;
            margin-bottom: 40px;
        }

        h2 {
            text-align: center;
            font-weight: bold;
            margin-bottom: 30px;
        }

        .table-green th {
            background-color: #82d8aa;
            color: #ffffff;
        }

        .table-striped tbody tr:nth-of-type(odd) {
            background-color: #eafaf1;
        }

        .table-hover tbody tr:hover {
            background-color: #a9dfbf;
        }

        .text-center {
            text-align: center;
        }
    </style>
</head>
<body>

<div class="page-container">
    <h2> Attendance History</h2>

    <table class="table table-bordered table-hover table-striped">
        <thead class="table-green">
            <tr>
                <th>Employee ID</th>
                <th>Status</th>
                <th>Timestamp</th>
            </tr>
        </thead>
        <tbody>
            <%
                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hrms", "root", "Mysql@01");

                    String sql = "SELECT emp_code, status, timestamp FROM attendance WHERE emp_code = ? ORDER BY timestamp DESC";
                    ps = con.prepareStatement(sql);
                    ps.setString(1, empCode);
                    rs = ps.executeQuery();

                    boolean hasData = false;
                    while (rs.next()) {
                        hasData = true;
            %>
                        <tr>
                            <td><%= rs.getString("emp_code") %></td>
                            <td><%= rs.getString("status") %></td>
                            <td><%= rs.getTimestamp("timestamp") %></td>
                        </tr>
            <%
                    }

                    if (!hasData) {
            %>
                        <tr>
                            <td colspan="3" class="text-center">No attendance records found.</td>
                        </tr>
            <%
                    }
                } catch (Exception e) {
                    out.println("<tr><td colspan='3' class='text-danger'>Error: " + e.getMessage() + "</td></tr>");
                } finally {
                    try { if (rs != null) rs.close(); } catch (Exception e) {}
                    try { if (ps != null) ps.close(); } catch (Exception e) {}
                    try { if (con != null) con.close(); } catch (Exception e) {}
                }
            %>
        </tbody>
    </table>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
