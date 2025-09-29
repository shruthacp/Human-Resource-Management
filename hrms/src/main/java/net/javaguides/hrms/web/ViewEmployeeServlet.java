//package net.javaguides.hrms.web;
//
//import net.javaguides.hrms.bean.Employee;
//import net.javaguides.hrms.database.EmployeeDao;
//
//import javax.servlet.RequestDispatcher;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import java.io.IOException;
//
//@WebServlet("/ViewEmployeeServlet")
//public class ViewEmployeeServlet extends HttpServlet {
//    private static final long serialVersionUID = 1L;
//
//    // Handles POST request
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        String empCode = request.getParameter("empCode");
//
//        EmployeeDao employeeDao = new EmployeeDao();
//        Employee emp = employeeDao.getEmployeeByCode(empCode);
//
//        if (emp != null) {
//            request.setAttribute("emp", emp);  // ✅ Use "emp" to match JSP attribute
//            RequestDispatcher dispatcher = request.getRequestDispatcher("employee-form.jsp"); // ✅ Reuse your form
//            dispatcher.forward(request, response);
//        } else {
//            response.getWriter().println("❌ Employee not found for code: " + empCode);
//        }
//    }
//
//    // Handles GET request
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        doPost(request, response);
//    }
//}
