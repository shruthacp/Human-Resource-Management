//package net.javaguides.hrms.web;
//
//import java.io.IOException;
//import javax.servlet.*;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.*;
//import java.sql.*;
//
//@WebServlet("/GetEmployeeServlet")
//public class GetEmployeeServlet extends HttpServlet {
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        String empCode = request.getParameter("empCode");
//        String empName = null;
//
//        try {
//            // Connect to your database
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            Connection con = DriverManager.getConnection(
//                    "jdbc:mysql://localhost:3306/", "root", "Mysql@01"); // change DB name/user/pass as per your setup
//
//            // Updated table and column names based on your MySQL structure
//            PreparedStatement ps = con.prepareStatement("SELECT emp_name FROM employee_master WHERE emp_code = ?");
//            ps.setString(1, empCode);
//            ResultSet rs = ps.executeQuery();
//
//            if (rs.next()) {
//                empName = rs.getString("emp_name");
//
//                request.setAttribute("empCode", empCode);
//                request.setAttribute("empName", empName);
//
//                RequestDispatcher rd = request.getRequestDispatcher("leave-form.jsp");
//                rd.forward(request, response);
//            } else {
//                request.setAttribute("error", "Employee code not found.");
//                RequestDispatcher rd = request.getRequestDispatcher("leave-apply.jsp");
//                rd.forward(request, response);
//            }
//
//            rs.close();
//            ps.close();
//            con.close();
//        } catch (Exception e) {
//            throw new ServletException("DB error: " + e.getMessage());
//        }
//    }
//}
