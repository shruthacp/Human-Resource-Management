package net.javaguides.hrms.web;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/AttendanceServlet")
public class AttendanceServlet extends HttpServlet {

    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/hrms";
    private static final String JDBC_USERNAME = "root";
    private static final String JDBC_PASSWORD = "Mysql@01";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        String empCode = (String) session.getAttribute("emp_code");

        if (empCode == null) {
            response.sendRedirect("employee_login.jsp");
            return;
        }

        String action = request.getParameter("action");

        if (action == null || (!action.equals("login") && !action.equals("logout"))) {
            response.sendRedirect("Attendance.jsp");
            return;
        }

        try (Connection con = DriverManager.getConnection(JDBC_URL, JDBC_USERNAME, JDBC_PASSWORD)) {
            // Insert the current action into the attendance table
            String insertQuery = "INSERT INTO attendance (emp_code, status, timestamp) VALUES (?, ?, NOW())";
            try (PreparedStatement ps = con.prepareStatement(insertQuery)) {
                ps.setString(1, empCode);
                ps.setString(2, action.equals("login") ? "Logged In" : "Logged Out");
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Optionally: forward to an error page or log
        }

        // Redirect back to the attendance page to refresh the status
        response.sendRedirect("Attendance.jsp");
    }
}
