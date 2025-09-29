//package net.javaguides.hrms.web;
//
//import javax.servlet.*;
//import javax.servlet.http.*;
//import java.io.IOException;
//import java.io.PrintWriter;
//import java.sql.*;
//
//import net.javaguides.hrms.database.EmployeeDao;
//import net.javaguides.hrms.bean.Employee;
//
//public class RegisterEmployeeServlet extends HttpServlet {
//
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        response.setContentType("text/html");
//        PrintWriter out = response.getWriter();
//
//        String actionType = request.getParameter("actionType");
//        String empCode = request.getParameter("empCode");
//        String empName = request.getParameter("empName");
//        String dob = request.getParameter("dob");
//        String address = request.getParameter("address");
//       
//
//        String country = request.getParameter("country");  // New field
//        String state = request.getParameter("state");      // New field
//        String email = request.getParameter("email");
//        String contactNo = request.getParameter("contactNo");
//        
//        
//        String emergencyContact = request.getParameter("emergencyContact");
//        String education = request.getParameter("educationQualification");
//        String department = request.getParameter("department");
//        String designation = request.getParameter("designation");
//        String dateOfResign = request.getParameter("dateOfResign");
//        String relievingDate = request.getParameter("relievingDate");
//        String nextCompany = request.getParameter("nextCompany");
//
//        try {
//            // If user selects "View"
//            if ("View".equalsIgnoreCase(actionType)) {
//                EmployeeDao dao = new EmployeeDao();
//                Employee emp = dao.getEmployeeByCode(empCode);
//
//                if (emp != null) {
//                    request.setAttribute("employee", emp);
//                } else {
//                    request.setAttribute("error", "Employee data not available.");
//                }
//                RequestDispatcher dispatcher = request.getRequestDispatcher("viewEmployee.jsp");
//                dispatcher.forward(request, response);
//                return;
//            }
//
//            // JDBC setup for Add/Modify
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            Connection con = DriverManager.getConnection(
//                "jdbc:mysql://localhost:3306/hrms", "root", "Mysql@01"
//            );
//
//            PreparedStatement ps;
//            int rows = 0;
//
//            // Modify an existing employee
//            if ("Modify".equalsIgnoreCase(actionType)) {
//                String query = "UPDATE employee_master SET emp_name=?, dob=?, address=?, country=?, state=?, email=?, contact_no=?, emergency_contact=?, education_qualification=?, department=?, designation=?, date_of_resign=?, relieving_date=?, next_company=? WHERE emp_code=?";
//                ps = con.prepareStatement(query);
//                ps.setString(1, empName);
//                ps.setDate(2, dob == null || dob.isEmpty() ? null : Date.valueOf(dob));
//                ps.setString(3, address);
//                ps.setString(4, country); // Added country
//                ps.setString(5, state);   // Added state
//                ps.setString(6, email);
//                ps.setString(7, contactNo);
//                ps.setString(8, emergencyContact);
//                ps.setString(9, education);
//                ps.setString(10, department);
//                ps.setString(11, designation);
//                ps.setDate(12, dateOfResign == null || dateOfResign.isEmpty() ? null : Date.valueOf(dateOfResign));
//                ps.setDate(13, relievingDate == null || relievingDate.isEmpty() ? null : Date.valueOf(relievingDate));
//                ps.setString(14, nextCompany);
//                ps.setString(15, empCode); // Correct parameter count
//                rows = ps.executeUpdate();
//
//                if (rows > 0) {
//                    out.println("<h2>Employee updated successfully!</h2>");
//                } else {
//                    out.println("<h2>No record found to update.</h2>");
//                }
//
//            } else { // Add new employee
//                String query = "INSERT INTO employee_master (emp_code, emp_name, dob, address, country, state, email, contact_no, emergency_contact, education_qualification, department, designation, date_of_resign, relieving_date, next_company) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
//                ps = con.prepareStatement(query);
//                ps.setString(1, empCode);
//                ps.setString(2, empName);
//                ps.setDate(3, dob == null || dob.isEmpty() ? null : Date.valueOf(dob));
//                ps.setString(4, address);
//                ps.setString(5, country); // Added country
//                ps.setString(6, state);   // Added state
//                ps.setString(7, email);
//                ps.setString(8, contactNo);
//                ps.setString(9, emergencyContact);
//                ps.setString(10, education);
//                ps.setString(11, department);
//                ps.setString(12, designation);
//                ps.setDate(13, dateOfResign == null || dateOfResign.isEmpty() ? null : Date.valueOf(dateOfResign));
//                ps.setDate(14, relievingDate == null || relievingDate.isEmpty() ? null : Date.valueOf(relievingDate));
//                ps.setString(15, nextCompany); // Correct parameter count
//                rows = ps.executeUpdate();
//
//                if (rows > 0) {
//                    out.println("<h2>Employee added successfully!</h2>");
//                } else {
//                    out.println("<h2>Failed to add employee.</h2>");
//                }
//            }
//
//            con.close();
//
//        } catch (Exception e) {
//            out.println("<h2>Error: " + e.getMessage() + "</h2>");
//            e.printStackTrace(out);
//        }
//    }
//
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        response.setContentType("text/html");
//        response.getWriter().println("<h3>Please submit the form using POST method.</h3>");
//    }
//}



package net.javaguides.hrms.web;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import net.javaguides.hrms.database.EmployeeDao;
import net.javaguides.hrms.bean.Employee;

public class RegisterEmployeeServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String actionType = request.getParameter("actionType");
        String empCode = request.getParameter("empCode");
        String empName = request.getParameter("empName");
        String dob = request.getParameter("dob");
        String address = request.getParameter("address");

        String country = request.getParameter("country");
        String state = request.getParameter("state");
        String pincode = request.getParameter("pincode"); // 🔹 New
        String email = request.getParameter("email");
        String contactNo = request.getParameter("contactNo");

        String emergencyContact = request.getParameter("emergencyContact");
        String education = request.getParameter("educationQualification");
        String department = request.getParameter("department");
        String designation = request.getParameter("designation");
        String dateOfResign = request.getParameter("dateOfResign");
        String relievingDate = request.getParameter("relievingDate");
        String nextCompany = request.getParameter("nextCompany");
        
        
        
        
     // 🔹 New additional fields
        String gender = request.getParameter("gender");
        String higherEducation = request.getParameter("higherEducation");
        String specialization = request.getParameter("specialization");
        String prevEmpFromDate = request.getParameter("prevEmpFromDate");
        String prevEmpToDate = request.getParameter("prevEmpToDate");
        String referenceName = request.getParameter("referenceName");
        String referenceContact = request.getParameter("referenceContact");


        try {
            // If user selects "View"
            if ("View".equalsIgnoreCase(actionType)) {
                EmployeeDao dao = new EmployeeDao();
                Employee emp = dao.getEmployeeByCode(empCode);

                if (emp != null) {
                    request.setAttribute("employee", emp);
                } else {
                    request.setAttribute("error", "Employee data not available.");
                }
                RequestDispatcher dispatcher = request.getRequestDispatcher("viewEmployee.jsp");
                dispatcher.forward(request, response);
                return;
            }

            // JDBC setup for Add/Modify
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hrms", "root", "Mysql@01"
            );

            PreparedStatement ps;
            int rows = 0;

            if ("Modify".equalsIgnoreCase(actionType)) {
                String query = "UPDATE employee_master SET emp_name=?, dob=?, address=?, country=?, state=?, pincode=?, email=?, contact_no=?, emergency_contact=?, education_qualification=?, department=?, designation=?, date_of_resign=?, relieving_date=?, next_company=?,  gender=?,higher_education=?,specialization=?,prev_emp_from_date=?,prev_emp_to_date=?,reference_name=?,reference_contact=? WHERE emp_code=?";
                ps = con.prepareStatement(query);
                ps.setString(1, empName);
                ps.setDate(2, dob == null || dob.isEmpty() ? null : Date.valueOf(dob));
                ps.setString(3, address);
                ps.setString(4, country);
                ps.setString(5, state);
                ps.setString(6, pincode); // 🔹 New
                ps.setString(7, email);
                ps.setString(8, contactNo);
                ps.setString(9, emergencyContact);
                ps.setString(10, education);
                ps.setString(11, department);
                ps.setString(12, designation);
                ps.setDate(13, dateOfResign == null || dateOfResign.isEmpty() ? null : Date.valueOf(dateOfResign));
                ps.setDate(14, relievingDate == null || relievingDate.isEmpty() ? null : Date.valueOf(relievingDate));
                ps.setString(15, nextCompany);
                
                
                ps.setString(16, gender);
                ps.setString(17, higherEducation);
                ps.setString(18, specialization);
                ps.setDate(19, prevEmpFromDate == null || prevEmpFromDate.isEmpty() ? null : Date.valueOf(prevEmpFromDate));
                ps.setDate(20, prevEmpToDate == null || prevEmpToDate.isEmpty() ? null : Date.valueOf(prevEmpToDate));
                ps.setString(21, referenceName);
                ps.setString(22, referenceContact);
                ps.setString(23, empCode);
                
//                
//                ps.setString(16, empCode);
                
                
                
                rows = ps.executeUpdate();

//                if (rows > 0) {
//                    out.println("<h2>Employee updated successfully!</h2>");
//                } else {
//                    out.println("<h2>No record found to update.</h2>");
//                }
                
                
                
                
                if (rows > 0) {
                    out.println("<script type=\"text/javascript\">");
                    out.println("alert('Employee updated successfully!');");
                    out.println("location='employee-form.jsp';");
                    out.println("</script>");
                } else {
                    out.println("<script type=\"text/javascript\">");
                    out.println("alert('No record found to update.');");
                    out.println("location='employee-form.jsp';");
                    out.println("</script>");
                }


            } else {
                String query = "INSERT INTO employee_master (emp_code, emp_name, dob, address, country, state, pincode, email, contact_no, emergency_contact, education_qualification, department, designation, date_of_resign, relieving_date, next_company, gender,higher_education,specialization,prev_emp_from_date,prev_emp_to_date,reference_name,reference_contact) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                ps = con.prepareStatement(query);
                ps.setString(1, empCode);
                ps.setString(2, empName);
                ps.setDate(3, dob == null || dob.isEmpty() ? null : Date.valueOf(dob));
                ps.setString(4, address);
                ps.setString(5, country);
                ps.setString(6, state);
                ps.setString(7, pincode); // 🔹 New
                ps.setString(8, email);
                ps.setString(9, contactNo);
                ps.setString(10, emergencyContact);
                ps.setString(11, education);
                ps.setString(12, department);
                ps.setString(13, designation);
                ps.setDate(14, dateOfResign == null || dateOfResign.isEmpty() ? null : Date.valueOf(dateOfResign));
                ps.setDate(15, relievingDate == null || relievingDate.isEmpty() ? null : Date.valueOf(relievingDate));
                ps.setString(16, nextCompany);
                
                
                ps.setString(17, gender);
                ps.setString(18, higherEducation);
                ps.setString(19, specialization);
                ps.setDate(20, prevEmpFromDate == null || prevEmpFromDate.isEmpty() ? null : Date.valueOf(prevEmpFromDate));
                ps.setDate(21, prevEmpToDate == null || prevEmpToDate.isEmpty() ? null : Date.valueOf(prevEmpToDate));
                ps.setString(22, referenceName);
                ps.setString(23, referenceContact);

                rows = ps.executeUpdate();

//                if (rows > 0) {
//                    out.println("<h2>Employee added successfully!</h2>");
//                } else {
//                    out.println("<h2>Failed to add employee.</h2>");
//                }
                
                
                
                if (rows > 0) {
                    out.println("<script type=\"text/javascript\">");
                    out.println("alert('Employee added successfully!');");
                    out.println("location='employee-form.jsp';");
                    out.println("</script>");
                } else {
                    out.println("<script type=\"text/javascript\">");
                    out.println("alert('Failed to add employee.');");
                    out.println("location='employee-form.jsp';");
                    out.println("</script>");
                }

                
                
            }

            con.close();

        } catch (Exception e) {
            out.println("<h2>Error: " + e.getMessage() + "</h2>");
            e.printStackTrace(out);
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        response.getWriter().println("<h3>Please submit the form using POST method.</h3>");
    }
}
