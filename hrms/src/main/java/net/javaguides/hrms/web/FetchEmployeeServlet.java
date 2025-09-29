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
//@WebServlet("/FetchEmployeeServlet")
//public class FetchEmployeeServlet extends HttpServlet {
//    private static final long serialVersionUID = 1L;
//
//    // Supports GET (from browser or form)
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        doPost(request, response);
//    }
//
//    // Handles POST
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        String empCode = request.getParameter("empCode");
//
//        if (empCode == null || empCode.trim().isEmpty()) {
//            request.setAttribute("message", "Please enter Employee Code to fetch data.");
//            request.getRequestDispatcher("employee-form.jsp").forward(request, response);
//            return;
//        }
//
//        EmployeeDao dao = new EmployeeDao();
//        Employee emp = dao.getEmployeeByCode(empCode);
//
//        if (emp != null) {
//            request.setAttribute("emp", emp);
//        } else {
//            request.setAttribute("message", "Employee not found for code: " + empCode);
//        }
//
//        request.getRequestDispatcher("employee-form.jsp").forward(request, response);
//    }
//}





package net.javaguides.hrms.web;

import net.javaguides.hrms.bean.Employee;
import net.javaguides.hrms.database.EmployeeDao;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/FetchEmployeeServlet")
public class FetchEmployeeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String empCode = request.getParameter("empCode");

        if (empCode == null || empCode.trim().isEmpty()) {
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().write("{ \"error\": \"Missing employee code\" }");
            return;
        }

        EmployeeDao dao = new EmployeeDao();
        Employee emp = dao.getEmployeeByCode(empCode);

        // AJAX request handling
        if ("XMLHttpRequest".equals(request.getHeader("X-Requested-With"))) {
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");

            if (emp != null) {
                String json = "{ \"name\": \"" + emp.getEmpName() + "\", \"email\": \"" + emp.getEmail() + "\" }";
                response.getWriter().write(json);
            } else {
                response.getWriter().write("{ \"error\": \"Employee not found\" }");
            }
            return;
        }

        // Fallback for normal form submission (if needed)
        if (emp != null) {
            request.setAttribute("emp", emp);
        } else {
            request.setAttribute("message", "Employee not found for code: " + empCode);
        }

        request.getRequestDispatcher("employee-form.jsp").forward(request, response);
    }
}
