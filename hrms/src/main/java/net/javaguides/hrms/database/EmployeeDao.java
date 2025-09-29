//package net.javaguides.hrms.database;
//
//import net.javaguides.hrms.bean.Employee;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//
//public class EmployeeDao {
//
//    public int registerEmployee(Employee emp) {
//        int result = 0;
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            Connection con = DriverManager.getConnection(
//                "jdbc:mysql://localhost:3306/hrms", "root", "Mysql@01"
//            );
//
//            String sql = "INSERT INTO employee_master (emp_code, emp_name, dob, address,pincode, country, state, email, contact_no, emergency_contact, education_qualification, department, designation, date_of_resign, relieving_date, next_company) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
//            PreparedStatement ps = con.prepareStatement(sql);
//
//            ps.setString(1, emp.getEmpCode());
//            ps.setString(2, emp.getEmpName());
//            ps.setDate(3, emp.getDob() != null ? new java.sql.Date(emp.getDob().getTime()) : null);
//            ps.setString(4, emp.getAddress());
//            ps.setString(5, emp.getPincode());
//           
//            ps.setString(6, emp.getCountry());
//            ps.setString(7, emp.getState());
//            
//            ps.setString(7, emp.getEmail());
//            ps.setString(8, emp.getContactNo());
//            ps.setString(9, emp.getEmergencyContact());
//            ps.setString(10, emp.getEducationQualification());
//            ps.setString(11, emp.getDepartment());
//            ps.setString(12, emp.getDesignation());
//            ps.setDate(13, emp.getDateOfResign() != null ? new java.sql.Date(emp.getDateOfResign().getTime()) : null);
//            ps.setDate(14, emp.getRelievingDate() != null ? new java.sql.Date(emp.getRelievingDate().getTime()) : null);
//            ps.setString(15, emp.getNextCompany());
//
//            result = ps.executeUpdate();
//        } catch (ClassNotFoundException | SQLException e) {
//            e.printStackTrace();
//        }
//        return result;
//    }
//
//    public Employee getEmployeeByCode(String empCode) {
//        Employee employee = null;
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            Connection con = DriverManager.getConnection(
//                "jdbc:mysql://localhost:3306/hrms", "root", "Mysql@01"
//            );
//
//            String sql = "SELECT * FROM employee_master WHERE emp_code = ?";
//            PreparedStatement ps = con.prepareStatement(sql);
//            ps.setString(1, empCode);
//            ResultSet rs = ps.executeQuery();
//
//            if (rs.next()) {
//                employee = new Employee();
//                employee.setEmpCode(rs.getString("emp_code"));
//                employee.setEmpName(rs.getString("emp_name"));
//                employee.setDob(rs.getDate("dob"));
//                employee.setAddress(rs.getString("address"));
//                employee.setCountry(rs.getString("country"));
//                employee.setState(rs.getString("state"));
//                employee.setPincode(rs.getString("pincode"));
//                
//                employee.setEmail(rs.getString("email"));
//                employee.setContactNo(rs.getString("contact_no"));
//                employee.setEmergencyContact(rs.getString("emergency_contact"));
//                employee.setEducationQualification(rs.getString("education_qualification"));
//                employee.setDepartment(rs.getString("department"));
//                employee.setDesignation(rs.getString("designation"));
//                employee.setDateOfResign(rs.getDate("date_of_resign"));
//                employee.setRelievingDate(rs.getDate("relieving_date"));
//                employee.setNextCompany(rs.getString("next_company"));
//            }
//        } catch (ClassNotFoundException | SQLException e) {
//            e.printStackTrace();
//        }
//        return employee;
//    }
//}



























//
//
//
//
//package net.javaguides.hrms.database;
//
//import net.javaguides.hrms.bean.Employee;
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;  // Add this import
//
//public class EmployeeDao {
//
//    public int registerEmployee(Employee emp) {
//        int result = 0;
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            Connection con = DriverManager.getConnection(
//                "jdbc:mysql://localhost:3306/hrms", "root", "Mysql@01"
//            );
//
//            String sql = "INSERT INTO employee_master (emp_code, emp_name, dob, address, pincode, country, state, email, contact_no, emergency_contact, education_qualification, department, designation, date_of_resign, relieving_date, next_company) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
//            PreparedStatement ps = con.prepareStatement(sql);
//
//            ps.setString(1, emp.getEmpCode());
//            ps.setString(2, emp.getEmpName());
//            ps.setDate(3, emp.getDob() != null ? new java.sql.Date(emp.getDob().getTime()) : null);
//            ps.setString(4, emp.getAddress());
//            ps.setString(5, emp.getPincode());
//            ps.setString(6, emp.getCountry());
//            ps.setString(7, emp.getState());
//            ps.setString(8, emp.getEmail());
//            ps.setString(9, emp.getContactNo());
//            ps.setString(10, emp.getEmergencyContact());
//            ps.setString(11, emp.getEducationQualification());
//            ps.setString(12, emp.getDepartment());
//            ps.setString(13, emp.getDesignation());
//            ps.setDate(14, emp.getDateOfResign() != null ? new java.sql.Date(emp.getDateOfResign().getTime()) : null);
//            ps.setDate(15, emp.getRelievingDate() != null ? new java.sql.Date(emp.getRelievingDate().getTime()) : null);
//            ps.setString(16, emp.getNextCompany());
//
//            result = ps.executeUpdate();
//        } catch (ClassNotFoundException | SQLException e) {  // Correct exception handling
//            e.printStackTrace();  // This will work now since e is a SQLException
//        }
//        return result;
//    }
//
//    public Employee getEmployeeByCode(String empCode) {
//        Employee employee = null;
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            Connection con = DriverManager.getConnection(
//                "jdbc:mysql://localhost:3306/hrms", "root", "Mysql@01"
//            );
//
//            String sql = "SELECT * FROM employee_master WHERE emp_code = ?";
//            PreparedStatement ps = con.prepareStatement(sql);
//            ps.setString(1, empCode);
//            ResultSet rs = ps.executeQuery();
//
//            if (rs.next()) {
//                employee = new Employee();
//                employee.setEmpCode(rs.getString("emp_code"));
//                employee.setEmpName(rs.getString("emp_name"));
//                employee.setDob(rs.getDate("dob"));
//                employee.setAddress(rs.getString("address"));
//                employee.setCountry(rs.getString("country"));
//                employee.setState(rs.getString("state"));
//                employee.setPincode(rs.getString("pincode"));  // Correctly set pincode here
//
//                employee.setEmail(rs.getString("email"));
//                employee.setContactNo(rs.getString("contact_no"));
//                employee.setEmergencyContact(rs.getString("emergency_contact"));
//                employee.setEducationQualification(rs.getString("education_qualification"));
//                employee.setDepartment(rs.getString("department"));
//                employee.setDesignation(rs.getString("designation"));
//                employee.setDateOfResign(rs.getDate("date_of_resign"));
//                employee.setRelievingDate(rs.getDate("relieving_date"));
//                employee.setNextCompany(rs.getString("next_company"));
//            }
//        } catch (ClassNotFoundException | SQLException e) {  // Correct exception handling
//            e.printStackTrace();  // This will work now since e is a SQLException
//        }
//        return employee;
//    }
//}

















//
//
//
//
//
//
//package net.javaguides.hrms.database;
//
//import net.javaguides.hrms.bean.Employee;
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//
//public class EmployeeDao {
//
//    public int registerEmployee(Employee emp) {
//        int result = 0;
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            Connection con = DriverManager.getConnection(
//                "jdbc:mysql://localhost:3306/hrms", "root", "Mysql@01"
//            );
//
//            String sql = "INSERT INTO employee_master (emp_code, emp_name, dob, address, pincode, country, state, email, contact_no, emergency_contact, education_qualification, department, designation, date_of_resign, relieving_date, next_company, gender, higher_education, specialization, prev_emp_from_date, prev_emp_to_date, reference_name, reference_contact) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
//            PreparedStatement ps = con.prepareStatement(sql);
//
//            // Setting values for the existing fields
//            ps.setString(1, emp.getEmpCode());
//            ps.setString(2, emp.getEmpName());
//            ps.setDate(3, emp.getDob() != null ? new java.sql.Date(emp.getDob().getTime()) : null);
//            ps.setString(4, emp.getAddress());
//            ps.setString(5, emp.getPincode());
//            ps.setString(6, emp.getCountry());
//            ps.setString(7, emp.getState());
//            ps.setString(8, emp.getEmail());
//            ps.setString(9, emp.getContactNo());
//            ps.setString(10, emp.getEmergencyContact());
//            ps.setString(11, emp.getEducationQualification());
//            ps.setString(12, emp.getDepartment());
//            ps.setString(13, emp.getDesignation());
//            ps.setDate(14, emp.getDateOfResign() != null ? new java.sql.Date(emp.getDateOfResign().getTime()) : null);
//            ps.setDate(15, emp.getRelievingDate() != null ? new java.sql.Date(emp.getRelievingDate().getTime()) : null);
//            ps.setString(16, emp.getNextCompany());
//
//            // Setting values for the new fields
//            ps.setString(17, emp.getGender());
//            ps.setString(18, emp.getHigherEducation());
//            ps.setString(19, emp.getSpecialization());
//            ps.setDate(20, emp.getPrevEmpFromDate() != null ? new java.sql.Date(emp.getPrevEmpFromDate().getTime()) : null);
//            ps.setDate(21, emp.getPrevEmpToDate() != null ? new java.sql.Date(emp.getPrevEmpToDate().getTime()) : null);
//            ps.setString(22, emp.getReferenceName());
//            ps.setString(23, emp.getReferenceContact());
//
//            result = ps.executeUpdate();
//        } catch (ClassNotFoundException | SQLException e) {
//            e.printStackTrace();
//        }
//        return result;
//    }
//
//    public Employee getEmployeeByCode(String empCode) {
//        Employee employee = null;
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            Connection con = DriverManager.getConnection(
//                "jdbc:mysql://localhost:3306/hrms", "root", "Mysql@01"
//            );
//
//            String sql = "SELECT * FROM employee_master WHERE emp_code = ?";
//            PreparedStatement ps = con.prepareStatement(sql);
//            ps.setString(1, empCode);
//            ResultSet rs = ps.executeQuery();
//
//            if (rs.next()) {
//                employee = new Employee();
//                employee.setEmpCode(rs.getString("emp_code"));
//                employee.setEmpName(rs.getString("emp_name"));
//                employee.setDob(rs.getDate("dob"));
//                employee.setAddress(rs.getString("address"));
//                employee.setCountry(rs.getString("country"));
//                employee.setState(rs.getString("state"));
//                employee.setPincode(rs.getString("pincode"));
//
//                employee.setEmail(rs.getString("email"));
//                employee.setContactNo(rs.getString("contact_no"));
//                employee.setEmergencyContact(rs.getString("emergency_contact"));
//                employee.setEducationQualification(rs.getString("education_qualification"));
//                employee.setDepartment(rs.getString("department"));
//                employee.setDesignation(rs.getString("designation"));
//                employee.setDateOfResign(rs.getDate("date_of_resign"));
//                employee.setRelievingDate(rs.getDate("relieving_date"));
//                employee.setNextCompany(rs.getString("next_company"));
//
//                // Getting values for the new fields
//                employee.setGender(rs.getString("gender"));
//                employee.setHigherEducation(rs.getString("higher_education"));
//                employee.setSpecialization(rs.getString("specialization"));
//                employee.setPrevEmpFromDate(rs.getDate("prev_emp_from_date"));
//                employee.setPrevEmpToDate(rs.getDate("prev_emp_to_date"));
//                employee.setReferenceName(rs.getString("reference_name"));
//                employee.setReferenceContact(rs.getString("reference_contact"));
//            }
//        } catch (ClassNotFoundException | SQLException e) {
//            e.printStackTrace();
//        }
//        return employee;
//    }
//}

























package net.javaguides.hrms.database;

import net.javaguides.hrms.bean.Employee;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeDao {

    public int registerEmployee(Employee emp) {
        int result = 0;
        
        
        
        String empCode = emp.getEmpCode();
        if (empCode == null || empCode.length() != 6) {
            System.out.println("Invalid Employee Code: must be exactly 6 characters.");
            return 0;
        }


        // Validate contact numbers
        String contact = emp.getContactNo();
        String emergency = emp.getEmergencyContact();
        
        String referenceContact = emp.getReferenceContact();

        if (contact == null || !contact.matches("\\d{10}")) {
            System.out.println("Invalid Contact No: must be exactly 10 digits.");
            return 0;
        }

        if (emergency == null || !emergency.matches("\\d{10}")) {
            System.out.println("Invalid Emergency Contact No: must be exactly 10 digits.");
            return 0;
        }
        
        if (referenceContact == null || !referenceContact.matches("\\d{10}")) {
            System.out.println("Invalid Reference Contact No: must be exactly 10 digits.");
            return 0;
        }

        
        

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hrms", "root", "Mysql@01"
            );

            String sql = "INSERT INTO employee_master (emp_code, emp_name, dob, address, pincode, country, state, email, contact_no, emergency_contact, education_qualification, department, designation, date_of_resign, relieving_date, next_company, gender, higher_education, specialization, prev_emp_from_date, prev_emp_to_date, reference_name, reference_contact) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            // Setting values for the existing fields
            ps.setString(1, emp.getEmpCode());
            ps.setString(2, emp.getEmpName());
            ps.setDate(3, emp.getDob() != null ? new java.sql.Date(emp.getDob().getTime()) : null);
            ps.setString(4, emp.getAddress());
            ps.setString(5, emp.getPincode());
            ps.setString(6, emp.getCountry());
            ps.setString(7, emp.getState());
            ps.setString(8, emp.getEmail());
            ps.setString(9, emp.getContactNo());
            ps.setString(10, emp.getEmergencyContact());
            ps.setString(11, emp.getEducationQualification());
            ps.setString(12, emp.getDepartment());
            ps.setString(13, emp.getDesignation());
            ps.setDate(14, emp.getDateOfResign() != null ? new java.sql.Date(emp.getDateOfResign().getTime()) : null);
            ps.setDate(15, emp.getRelievingDate() != null ? new java.sql.Date(emp.getRelievingDate().getTime()) : null);
            ps.setString(16, emp.getNextCompany());

            // Setting values for the new fields
            ps.setString(17, emp.getGender());
            ps.setString(18, emp.getHigherEducation());
            ps.setString(19, emp.getSpecialization());
            ps.setDate(20, emp.getPrevEmpFromDate() != null ? new java.sql.Date(emp.getPrevEmpFromDate().getTime()) : null);
            ps.setDate(21, emp.getPrevEmpToDate() != null ? new java.sql.Date(emp.getPrevEmpToDate().getTime()) : null);
            ps.setString(22, emp.getReferenceName());
            ps.setString(23, emp.getReferenceContact());

            result = ps.executeUpdate();
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    public Employee getEmployeeByCode(String empCode) {
        Employee employee = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hrms", "root", "Mysql@01"
            );

            String sql = "SELECT * FROM employee_master WHERE emp_code = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, empCode);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                employee = new Employee();
                employee.setEmpCode(rs.getString("emp_code"));
                employee.setEmpName(rs.getString("emp_name"));
                employee.setDob(rs.getDate("dob"));
                employee.setAddress(rs.getString("address"));
                employee.setCountry(rs.getString("country"));
                employee.setState(rs.getString("state"));
                employee.setPincode(rs.getString("pincode"));
                employee.setEmail(rs.getString("email"));
                employee.setContactNo(rs.getString("contact_no"));
                employee.setEmergencyContact(rs.getString("emergency_contact"));
                employee.setEducationQualification(rs.getString("education_qualification"));
                employee.setDepartment(rs.getString("department"));
                employee.setDesignation(rs.getString("designation"));
                employee.setDateOfResign(rs.getDate("date_of_resign"));
                employee.setRelievingDate(rs.getDate("relieving_date"));
                employee.setNextCompany(rs.getString("next_company"));
                employee.setGender(rs.getString("gender"));
                employee.setHigherEducation(rs.getString("higher_education"));
                employee.setSpecialization(rs.getString("specialization"));
                employee.setPrevEmpFromDate(rs.getDate("prev_emp_from_date"));
                employee.setPrevEmpToDate(rs.getDate("prev_emp_to_date"));
                employee.setReferenceName(rs.getString("reference_name"));
                employee.setReferenceContact(rs.getString("reference_contact"));
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return employee;
    }
}
