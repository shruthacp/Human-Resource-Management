
package net.javaguides.hrms.web;

import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/LeaveMasterServlet")
public class LeaveMasterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String empCode = request.getParameter("emp_code");
        int year = Integer.parseInt(request.getParameter("year"));
        int casualLeave = Integer.parseInt(request.getParameter("casual_leave"));
        int earnedLeave = Integer.parseInt(request.getParameter("earned_leave"));
        String maternityStr = request.getParameter("maternity_leave");
        int maternityLeave = maternityStr.isEmpty() ? 0 : Integer.parseInt(maternityStr);
        String action = request.getParameter("action");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hrms", "root", "Mysql@01");

            if ("Add".equals(action)) {
                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO leave_master(emp_code, year, casual_leave, earned_leave, maternity_leave) VALUES (?, ?, ?, ?, ?)");
                ps.setString(1, empCode);
                ps.setInt(2, year);
                ps.setInt(3, casualLeave);
                ps.setInt(4, earnedLeave);
                ps.setInt(5, maternityLeave);
                ps.executeUpdate();
                response.getWriter().println("<h3>Leave record added successfully!</h3>");
            } else if ("Modify".equals(action)) {
                PreparedStatement ps = con.prepareStatement(
                    "UPDATE leave_master SET casual_leave=?, earned_leave=?, maternity_leave=? WHERE emp_code=? AND year=?");
                ps.setInt(1, casualLeave);
                ps.setInt(2, earnedLeave);
                ps.setInt(3, maternityLeave);
                ps.setString(4, empCode);
                ps.setInt(5, year);
                ps.executeUpdate();
                response.getWriter().println("<h3>Leave record modified successfully!</h3>");
            } else if ("View".equals(action)) {
                PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM leave_master WHERE emp_code=? AND year=?");
                ps.setString(1, empCode);
                ps.setInt(2, year);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    response.getWriter().println("<br>Emp Code: " + rs.getString("emp_code"));
                    response.getWriter().println("<br>Year: " + rs.getInt("year"));
                    response.getWriter().println("<br>Casual Leave: " + rs.getInt("casual_leave"));
                    response.getWriter().println("<br>Earned Leave: " + rs.getInt("earned_leave"));
                    response.getWriter().println("<br>Maternity Leave: " + rs.getInt("maternity_leave"));
                }
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
//LeaveMasterServlet