//package net.javaguides.hrms.database;
//
//import java.sql.*;
//import java.util.*;
//import net.javaguides.hrms.bean.HolidayGroup;
//
//public class HolidayGroupDao {
//    private final String jdbcURL = "jdbc:mysql://localhost:3306/hrms";
//    private final String jdbcUsername = "root";
//    private final String jdbcPassword = "Mysql@01";
//
//    private static final String INSERT_GROUP_SQL = "INSERT INTO holiday_group (name) VALUES (?);";
//    private static final String SELECT_ALL_GROUPS = "SELECT * FROM holiday_group";
//    private static final String UPDATE_GROUP_SQL = "UPDATE holiday_group SET name=? WHERE id=?";
//    private static final String DELETE_GROUP_SQL = "DELETE FROM holiday_group WHERE id=?";
//
//    protected Connection getConnection() throws SQLException {
//        return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
//    }
//
//    public List<HolidayGroup> getAllGroups() {
//        List<HolidayGroup> groups = new ArrayList<>();
//        try (Connection connection = getConnection();
//             PreparedStatement ps = connection.prepareStatement(SELECT_ALL_GROUPS);
//             ResultSet rs = ps.executeQuery()) {
//            while (rs.next()) {
//                groups.add(new HolidayGroup(rs.getInt("id"), rs.getString("name")));
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return groups;
//    }
//
//    public void insertGroup(String name) {
//        try (Connection connection = getConnection();
//             PreparedStatement ps = connection.prepareStatement(INSERT_GROUP_SQL)) {
//            ps.setString(1, name);
//            ps.executeUpdate();
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }
//
//    public void updateGroup(int id, String name) {
//        try (Connection connection = getConnection();
//             PreparedStatement ps = connection.prepareStatement(UPDATE_GROUP_SQL)) {
//            ps.setString(1, name);
//            ps.setInt(2, id);
//            ps.executeUpdate();
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }
//
//    public void deleteGroup(int id) {
//        try (Connection connection = getConnection();
//             PreparedStatement ps = connection.prepareStatement(DELETE_GROUP_SQL)) {
//            ps.setInt(1, id);
//            ps.executeUpdate();
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }
//}





package net.javaguides.hrms.database;

import java.sql.*;
import java.util.*;
import net.javaguides.hrms.bean.HolidayGroup;

public class HolidayGroupDao {
    private final String jdbcURL = "jdbc:mysql://localhost:3306/hrms";
    private final String jdbcUsername = "root";
    private final String jdbcPassword = "Mysql@01";

    private static final String INSERT_GROUP_SQL = "INSERT INTO holiday_group (group_name) VALUES (?);";
    private static final String SELECT_ALL_GROUPS = "SELECT * FROM holiday_group";
    private static final String UPDATE_GROUP_SQL = "UPDATE holiday_group SET group_name=? WHERE group_id=?";
    private static final String DELETE_GROUP_SQL = "DELETE FROM holiday_group WHERE group_id=?";

    protected Connection getConnection() throws SQLException {
        return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
    }

    public List<HolidayGroup> getAllGroups() {
        List<HolidayGroup> groups = new ArrayList<>();
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(SELECT_ALL_GROUPS);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                groups.add(new HolidayGroup(rs.getInt("group_id"), rs.getString("group_name")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return groups;
    }

    public boolean insertGroup(String name) {
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(INSERT_GROUP_SQL)) {
        	 System.out.println("Connected to DB: " + connection.getCatalog());
            ps.setString(1, name);
            int rowsInserted = ps.executeUpdate();
            System.out.println("Rows Inserted: " + rowsInserted);
            return rowsInserted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateGroup(int id, String name) {
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(UPDATE_GROUP_SQL)) {
        	
            ps.setString(1, name);
            ps.setInt(2, id);
            int rowsUpdated = ps.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteGroup(int id) {
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(DELETE_GROUP_SQL)) {
            ps.setInt(1, id);
            int rowsDeleted = ps.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
