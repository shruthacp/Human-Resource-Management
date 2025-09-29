<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*, javax.servlet.http.*, javax.servlet.*"%>
<%@ page session="true"%>

<%
    String empCode = (String) session.getAttribute("emp_code");
    if (empCode == null) {
        response.sendRedirect("employee_login.jsp");
        return;
    }

    boolean isLoggedIn = false;
    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hrms", "root", "Mysql@01");

        // Check the most recent attendance record for today's date
        String checkAttendanceQuery = "SELECT status FROM attendance WHERE emp_code = ? AND DATE(timestamp) = CURDATE() ORDER BY timestamp DESC LIMIT 1";
        ps = con.prepareStatement(checkAttendanceQuery);
        ps.setString(1, empCode);
        rs = ps.executeQuery();

        if (rs.next()) {
            String status = rs.getString("status");
            if ("Logged In".equals(status)) {
                isLoggedIn = true;
            }
        }

    } catch (Exception e) {
        out.println("<p>Error: " + e.getMessage() + "</p>");
    } finally {
        try { if (rs != null) rs.close(); } catch (Exception e) {}
        try { if (ps != null) ps.close(); } catch (Exception e) {}
        try { if (con != null) con.close(); } catch (Exception e) {}
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Attendance Page</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
    <style>
        body {
            background-color: #f0f2f5;
        }
        .card {
            border-radius: 1rem;
            box-shadow: 0 8px 24px rgba(0, 0, 0, 0.1);
        }
        .attendance-status {
            font-size: 1.2rem;
        }
        .status-icon {
            font-size: 2rem;
        }
    </style>
</head>
<body>

<div class="d-flex align-items-center justify-content-center min-vh-100">
    <div class="card p-5" style="max-width: 500px; width: 100%;">
        <h2 class="text-center mb-4">Employee Attendance</h2>

        <div class="attendance-status text-center mb-4">
            <% if (isLoggedIn) { %>
                <p class="text-success">
                    <i class="bi bi-check-circle-fill status-icon"></i><br>
                    You are currently <strong>Logged In</strong>.
                </p>
            <% } else { %>
                <p class="text-danger">
                    <i class="bi bi-x-circle-fill status-icon"></i><br>
                    You are currently <strong>Logged Out</strong>.
                </p>
            <% } %>
        </div>

        <form action="AttendanceServlet" method="post">
            <% if (isLoggedIn) { %>
                <button type="submit" class="btn btn-danger w-100 py-2" name="action" value="logout">Log Out</button>
            <% } else { %>
                <button type="submit" class="btn btn-success w-100 py-2" name="action" value="login">Log In</button>
            <% } %>
        </form>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
