package net.javaguides.hrms.database;

import net.javaguides.hrms.bean.Leave;
import java.sql.*;
import java.util.*;

public class LeaveDao {

    private final String jdbcURL = "jdbc:mysql://localhost:3306/hrms";
    private final String jdbcUsername = "root";
    private final String jdbcPassword = "Mysql@01"; // ✅ Change to your MySQL password

    private static final String INSERT_LEAVE_SQL = "INSERT INTO leave_master (leave_code, leave_type, description, no_of_days) VALUES (?, ?, ?, ?)";
    private static final String UPDATE_LEAVE_SQL = "UPDATE leave_master SET leave_type = ?, description = ?, no_of_days = ? WHERE leave_code = ?";
    private static final String SELECT_LEAVE_BY_CODE = "SELECT * FROM leave_master WHERE leave_code = ?";
    private static final String SELECT_ALL_LEAVES = "SELECT * FROM leave_master";

    public LeaveDao() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    protected Connection getConnection() throws SQLException {
        return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
    }

    public void insertLeave(Leave leave) throws SQLException {
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(INSERT_LEAVE_SQL)) {
            ps.setString(1, leave.getLeaveCode());
            ps.setString(2, leave.getLeaveType());
            ps.setString(3, leave.getDescription());
            ps.setInt(4, leave.getNoOfDays());
            ps.executeUpdate();
        }
    }

    public void updateLeave(Leave leave) throws SQLException {
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(UPDATE_LEAVE_SQL)) {
            ps.setString(1, leave.getLeaveType());
            ps.setString(2, leave.getDescription());
            ps.setInt(3, leave.getNoOfDays());
            ps.setString(4, leave.getLeaveCode());
            ps.executeUpdate();
        }
    }

    public Leave getLeaveByCode(String code) throws SQLException {
        Leave leave = null;
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(SELECT_LEAVE_BY_CODE)) {
            ps.setString(1, code);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                leave = new Leave();
                leave.setLeaveCode(rs.getString("leave_code"));
                leave.setLeaveType(rs.getString("leave_type"));
                leave.setDescription(rs.getString("description"));
                leave.setNoOfDays(rs.getInt("no_of_days"));
            }
        }
        return leave;
    }

    public List<Leave> getAllLeaves() throws SQLException {
        List<Leave> leaves = new ArrayList<>();
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(SELECT_ALL_LEAVES)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Leave leave = new Leave();
                leave.setLeaveCode(rs.getString("leave_code"));
                leave.setLeaveType(rs.getString("leave_type"));
                leave.setDescription(rs.getString("description"));
                leave.setNoOfDays(rs.getInt("no_of_days"));
                leaves.add(leave);
            }
        }
        return leaves;
    }
}
