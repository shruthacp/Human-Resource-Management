//package net.javaguides.hrms.database;
//
//import java.sql.*;
//import net.javaguides.hrms.bean.Salary;
//import net.javaguides.hrms.util.DBConnection;
//
//public class SalaryDAO {
//
//    // Add salary to the database
//    public boolean addSalary(Salary salary) {
//        boolean result = false;
//        Connection con = null;
//        PreparedStatement pst = null;
//
//        try {
//            con = DBConnection.getConnection();
//            String sql = "INSERT INTO salary (emp_code, emp_name, salary, paid_days, pf_sal, esi_sal, pt, month, year, "
//                       + "gross_salary, pf_ee, pf_er, esic_ee, esic_er, deduction, net_salary) "
//                       + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
//
//            pst = con.prepareStatement(sql);
//            pst.setString(1, salary.getEmpCode());
//            pst.setString(2, salary.getEmpName());
//            pst.setDouble(3, salary.getSalary());
//            pst.setInt(4, salary.getPaidDays());
//            pst.setDouble(5, salary.getPfSal());
//            pst.setDouble(6, salary.getEsiSal());
//            pst.setDouble(7, salary.getPt());
//            pst.setString(8, salary.getMonth());
//            pst.setInt(9, salary.getYear());
//            pst.setDouble(10, salary.getGrossSalary());
//            pst.setDouble(11, salary.getPfEe());
//            pst.setDouble(12, salary.getPfEr());
//            pst.setDouble(13, salary.getEsicEe());
//            pst.setDouble(14, salary.getEsicEr());
//            pst.setDouble(15, salary.getDeduction());
//            pst.setDouble(16, salary.getNetSalary());
//
//            result = pst.executeUpdate() > 0;
//        } catch (SQLException e) {
//            e.printStackTrace();
//        } finally {
//            try {
//                if (pst != null) pst.close();
//                if (con != null) con.close();
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//            }
//        }
//
//        return result;
//    }
//
//    // Get salary details by employee code
//    public Salary getSalaryByEmpCode(String empCode) {
//        Salary salary = null;
//        Connection con = null;
//        PreparedStatement pst = null;
//        ResultSet rs = null;
//
//        try {
//            con = DBConnection.getConnection();
//            String sql = "SELECT * FROM salary WHERE emp_code = ?";
//            pst = con.prepareStatement(sql);
//            pst.setString(1, empCode);
//            rs = pst.executeQuery();
//
//            if (rs.next()) {
//                salary = new Salary();
//                salary.setEmpCode(rs.getString("emp_code"));
//                salary.setEmpName(rs.getString("emp_name"));
//                salary.setSalary(rs.getDouble("salary"));
//                salary.setPaidDays(rs.getInt("paid_days"));
//                salary.setPfSal(rs.getDouble("pf_sal"));
//                salary.setEsiSal(rs.getDouble("esi_sal"));
//                salary.setPt(rs.getDouble("pt"));
//                salary.setMonth(rs.getString("month"));
//                salary.setYear(rs.getInt("year"));
//                salary.calculateSalary();
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        } finally {
//            try {
//                if (rs != null) rs.close();
//                if (pst != null) pst.close();
//                if (con != null) con.close();
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//            }
//        }
//
//        return salary;
//    }
//
//    // Get salary details by employee code, month, and year
//    public Salary getSalaryByEmpCodeMonthYear(String empCode, String month, int year) {
//        Salary salary = null;
//        Connection con = null;
//        PreparedStatement pst = null;
//        ResultSet rs = null;
//
//        try {
//            con = DBConnection.getConnection();
//            String sql = "SELECT * FROM salary WHERE emp_code = ? AND month = ? AND year = ?";
//            pst = con.prepareStatement(sql);
//            pst.setString(1, empCode);
//            pst.setString(2, month);
//            pst.setInt(3, year);
//            rs = pst.executeQuery();
//
//            if (rs.next()) {
//                salary = new Salary();
//                salary.setEmpCode(rs.getString("emp_code"));
//                salary.setEmpName(rs.getString("emp_name"));
//                salary.setSalary(rs.getDouble("salary"));
//                salary.setPaidDays(rs.getInt("paid_days"));
//                salary.setPfSal(rs.getDouble("pf_sal"));
//                salary.setEsiSal(rs.getDouble("esi_sal"));
//                salary.setPt(rs.getDouble("pt"));
//                salary.setMonth(rs.getString("month"));
//                salary.setYear(rs.getInt("year"));
//                salary.calculateSalary();
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        } finally {
//            try {
//                if (rs != null) rs.close();
//                if (pst != null) pst.close();
//                if (con != null) con.close();
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//            }
//        }
//
//        return salary;
//    }
//
//    // Delete salary by emp_code
//    public static boolean deleteSalaryByEmpCode(String empCode) {
//        boolean result = false;
//        Connection con = null;
//        PreparedStatement pst = null;
//
//        try {
//            con = DBConnection.getConnection();
//            String sql = "DELETE FROM salary WHERE emp_code = ?";
//            pst = con.prepareStatement(sql);
//            pst.setString(1, empCode);
//            result = pst.executeUpdate() > 0;
//        } catch (SQLException e) {
//            e.printStackTrace();
//        } finally {
//            try {
//                if (pst != null) pst.close();
//                if (con != null) con.close();
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//            }
//        }
//
//        return result;
//    }
//}









//
//package net.javaguides.hrms.database;
//
//import java.sql.*;
//import net.javaguides.hrms.bean.Salary;
//import net.javaguides.hrms.util.DBConnection;
//
//public class SalaryDAO {
//
//    public boolean addSalary(Salary salary) {
//        String sql = "INSERT INTO salary (emp_code, emp_name, salary, paid_days, pf_sal, esi_sal, pt, month, year, "
//                   + "gross_salary, pf_ee, pf_er, esic_ee, esic_er, deduction, net_salary) "
//                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement pst = con.prepareStatement(sql)) {
//
//            pst.setString(1, salary.getEmpCode());
//            pst.setString(2, salary.getEmpName());
//            pst.setDouble(3, salary.getSalary());
//            pst.setInt(4, salary.getPaidDays());
//            pst.setDouble(5, salary.getPfSal());
//            pst.setDouble(6, salary.getEsiSal());
//            pst.setDouble(7, salary.getPt());
//            pst.setString(8, salary.getMonth());
//            pst.setInt(9, salary.getYear());
//            pst.setDouble(10, salary.getGrossSalary());
//            pst.setDouble(11, salary.getPfEe());
//            pst.setDouble(12, salary.getPfEr());
//            pst.setDouble(13, salary.getEsicEe());
//            pst.setDouble(14, salary.getEsicEr());
//            pst.setDouble(15, salary.getDeduction());
//            pst.setDouble(16, salary.getNetSalary());
//
//            return pst.executeUpdate() > 0;
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    public Salary getSalaryByEmpCode(String empCode) {
//        String sql = "SELECT * FROM salary WHERE emp_code = ?";
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement pst = con.prepareStatement(sql)) {
//
//            pst.setString(1, empCode);
//
//            try (ResultSet rs = pst.executeQuery()) {
//                if (rs.next()) {
//                    Salary salary = new Salary();
//                    salary.setEmpCode(rs.getString("emp_code"));
//                    salary.setEmpName(rs.getString("emp_name"));
//                    salary.setSalary(rs.getDouble("salary"));
//                    salary.setPaidDays(rs.getInt("paid_days"));
//                    salary.setPfSal(rs.getDouble("pf_sal"));
//                    salary.setEsiSal(rs.getDouble("esi_sal"));
//                    salary.setPt(rs.getDouble("pt"));
//                    salary.setMonth(rs.getString("month"));
//                    salary.setYear(rs.getInt("year"));
//                    salary.calculateSalary();
//                    return salary;
//                }
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return null;
//    }
//
//    public Salary getSalaryByEmpCodeMonthYear(String empCode, String month, int year) {
//        String sql = "SELECT * FROM salary WHERE emp_code = ? AND month = ? AND year = ?";
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement pst = con.prepareStatement(sql)) {
//
//            pst.setString(1, empCode);
//            pst.setString(2, month);
//            pst.setInt(3, year);
//
//            try (ResultSet rs = pst.executeQuery()) {
//                if (rs.next()) {
//                    Salary salary = new Salary();
//                    salary.setEmpCode(rs.getString("emp_code"));
//                    salary.setEmpName(rs.getString("emp_name"));
//                    salary.setSalary(rs.getDouble("salary"));
//                    salary.setPaidDays(rs.getInt("paid_days"));
//                    salary.setPfSal(rs.getDouble("pf_sal"));
//                    salary.setEsiSal(rs.getDouble("esi_sal"));
//                    salary.setPt(rs.getDouble("pt"));
//                    salary.setMonth(rs.getString("month"));
//                    salary.setYear(rs.getInt("year"));
//                    salary.calculateSalary();
//                    return salary;
//                }
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return null;
//    }
//
//    public boolean deleteSalaryByEmpCode(String empCode) {
//        String sql = "DELETE FROM salary WHERE emp_code = ?";
//        try (Connection con = DBConnection.getConnection();
//             PreparedStatement pst = con.prepareStatement(sql)) {
//
//            pst.setString(1, empCode);
//            return pst.executeUpdate() > 0;
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//}









package net.javaguides.hrms.database;

import net.javaguides.hrms.bean.Salary;








import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class SalaryDAO {
    private final String jdbcURL = "jdbc:mysql://localhost:3306/hrms";
    private final String jdbcUsername = "root";
    private final String jdbcPassword = "Mysql@01";

    public boolean saveSalary(Salary s) {
        boolean success = false;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);

            String sql = "INSERT INTO salaries (empCode, month, year, salary, paidDays, pfSal, esiSal, pt, " +
                         "grossSalary, pfEe, pfEr, esicEe, esicEr, deduction, netSalary, status) " +
                         "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, s.getEmpCode());
            ps.setString(2, s.getMonth());
            ps.setString(3, s.getYear());
            ps.setDouble(4, s.getSalary());
            ps.setDouble(5, s.getPaidDays());
            ps.setDouble(6, s.getPfSal());
            ps.setDouble(7, s.getEsiSal());
            ps.setDouble(8, s.getPt());
            ps.setDouble(9, s.getGrossSalary());
            ps.setDouble(10, s.getPfEe());
            ps.setDouble(11, s.getPfEr());
            ps.setDouble(12, s.getEsicEe());
            ps.setDouble(13, s.getEsicEr());
            ps.setDouble(14, s.getDeduction());
            ps.setDouble(15, s.getNetSalary());
            ps.setString(16, s.getStatus());

            success = ps.executeUpdate() > 0;
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return success;
    }
}
