//////package net.javaguides.hrms.database;
//////
//////import net.javaguides.hrms.bean.Holiday;
//////
//////import java.sql.*;
//////import java.util.ArrayList;
//////import java.util.List;
//////
//////public class HolidayDao {
//////
//////    private final String jdbcURL = "jdbc:mysql://localhost:3306/hrms";
//////    private final String jdbcUsername = "root";
//////    private final String jdbcPassword = "Mysql@01";
//////
//////    // Updated SQL queries to include 'year' and 'group_name'
//////    private static final String INSERT_HOLIDAY_SQL = "INSERT INTO holiday_master (holiday_name, holiday_date, description, year, group_name) VALUES (?, ?, ?, ?, ?)";
//////    private static final String SELECT_ALL_HOLIDAYS = "SELECT * FROM holiday_master ORDER BY holiday_date ASC";
//////    private static final String SELECT_HOLIDAYS_BY_YEAR_GROUP = "SELECT * FROM holiday_master WHERE year = ? AND group_name = ? ORDER BY holiday_date ASC";
//////    private static final String UPDATE_HOLIDAY_SQL = "UPDATE holiday_master SET holiday_name = ?, holiday_date = ?, description = ?, year = ?, group_name = ? WHERE id = ?";
//////    private static final String DELETE_HOLIDAY_SQL = "DELETE FROM holiday_master WHERE id = ?";
//////
//////    protected Connection getConnection() {
//////        Connection connection = null;
//////        try {
//////            Class.forName("com.mysql.cj.jdbc.Driver");
//////            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
//////        } catch (SQLException | ClassNotFoundException e) {
//////            e.printStackTrace();
//////        }
//////        return connection;
//////    }
//////
//////    // Updated insert method to handle 'year' and 'group_name'
//////    public void insertHoliday(Holiday holiday) {
//////        try (Connection connection = getConnection();
//////             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_HOLIDAY_SQL)) {
//////
//////            preparedStatement.setString(1, holiday.getHolidayName());
//////            preparedStatement.setString(2, holiday.getHolidayDate());
//////            preparedStatement.setString(3, holiday.getDescription());
//////            preparedStatement.setInt(4, holiday.getYear());  // New year field
//////            preparedStatement.setString(5, holiday.getGroupName());  // New group_name field
//////            preparedStatement.executeUpdate();
//////
//////        } catch (SQLException e) {
//////            e.printStackTrace();
//////        }
//////    }
//////
//////    // Method to fetch holidays by year and group name
//////    public List<Holiday> getHolidaysByYearAndGroup(int year, String groupName) {
//////        List<Holiday> holidays = new ArrayList<>();
//////        try (Connection connection = getConnection();
//////             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_HOLIDAYS_BY_YEAR_GROUP)) {
//////
//////            preparedStatement.setInt(1, year);
//////            preparedStatement.setString(2, groupName);
//////            ResultSet rs = preparedStatement.executeQuery();
//////            while (rs.next()) {
//////                Holiday holiday = new Holiday();
//////                holiday.setId(rs.getInt("id"));
//////                holiday.setHolidayName(rs.getString("holiday_name"));
//////                holiday.setHolidayDate(rs.getString("holiday_date"));
//////                holiday.setDescription(rs.getString("description"));
//////                holiday.setYear(rs.getInt("year"));
//////                holiday.setGroupName(rs.getString("group_name"));
//////                holidays.add(holiday);
//////            }
//////
//////        } catch (SQLException e) {
//////            e.printStackTrace();
//////        }
//////        return holidays;
//////    }
//////
//////    public List<Holiday> getAllHolidays() {
//////        List<Holiday> holidays = new ArrayList<>();
//////        try (Connection connection = getConnection();
//////             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_HOLIDAYS)) {
//////
//////            ResultSet rs = preparedStatement.executeQuery();
//////            while (rs.next()) {
//////                Holiday holiday = new Holiday();
//////                holiday.setId(rs.getInt("id"));
//////                holiday.setHolidayName(rs.getString("holiday_name"));
//////                holiday.setHolidayDate(rs.getString("holiday_date"));
//////                holiday.setDescription(rs.getString("description"));
//////                holiday.setYear(rs.getInt("year"));
//////                holiday.setGroupName(rs.getString("group_name"));
//////                holidays.add(holiday);
//////            }
//////
//////        } catch (SQLException e) {
//////            e.printStackTrace();
//////        }
//////        return holidays;
//////    }
//////
//////    public boolean updateHoliday(Holiday holiday) {
//////        boolean rowUpdated = false;
//////        try (Connection connection = getConnection();
//////             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_HOLIDAY_SQL)) {
//////
//////            preparedStatement.setString(1, holiday.getHolidayName());
//////            preparedStatement.setString(2, holiday.getHolidayDate());
//////            preparedStatement.setString(3, holiday.getDescription());
//////            preparedStatement.setInt(4, holiday.getYear());  // New year field
//////            preparedStatement.setString(5, holiday.getGroupName());  // New group_name field
//////            preparedStatement.setInt(6, holiday.getId());
//////
//////            rowUpdated = preparedStatement.executeUpdate() > 0;
//////        } catch (SQLException e) {
//////            e.printStackTrace();
//////        }
//////        return rowUpdated;
//////    }
//////
//////    public boolean deleteHoliday(int id) {
//////        boolean rowDeleted = false;
//////        try (Connection connection = getConnection();
//////             PreparedStatement statement = connection.prepareStatement(DELETE_HOLIDAY_SQL)) {
//////
//////            statement.setInt(1, id);
//////            rowDeleted = statement.executeUpdate() > 0;
//////
//////        } catch (SQLException e) {
//////            e.printStackTrace();
//////        }
//////        return rowDeleted;
//////    }
//////}
////
////
////
//////
//////
//////
//////package net.javaguides.hrms.database;
//////
//////import net.javaguides.hrms.bean.Holiday;
//////
//////import java.sql.*;
//////import java.util.ArrayList;
//////import java.util.List;
//////
//////public class HolidayDao {
//////
//////    private final String jdbcURL = "jdbc:mysql://localhost:3306/hrms";
//////    private final String jdbcUsername = "root";
//////    private final String jdbcPassword = "Mysql@01";
//////
//////    private static final String INSERT_HOLIDAY_SQL = "INSERT INTO holiday_master (holiday_name, holiday_date, description, year, group_name) VALUES (?, ?, ?, ?, ?)";
//////    private static final String SELECT_ALL_HOLIDAYS = "SELECT * FROM holiday_master ORDER BY holiday_date ASC";
//////    private static final String SELECT_HOLIDAYS_BY_YEAR = "SELECT * FROM holiday_master WHERE YEAR(holiday_date) = ? ORDER BY holiday_date ASC";
//////    private static final String UPDATE_HOLIDAY_SQL = "UPDATE holiday_master SET holiday_name = ?, holiday_date = ?, description = ?, year = ?, group_name = ? WHERE id = ?";
//////    private static final String DELETE_HOLIDAY_SQL = "DELETE FROM holiday_master WHERE id = ?";
//////
//////    protected Connection getConnection() {
//////        Connection connection = null;
//////        try {
//////            Class.forName("com.mysql.cj.jdbc.Driver");
//////            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
//////        } catch (SQLException | ClassNotFoundException e) {
//////            e.printStackTrace();
//////        }
//////        return connection;
//////    }
//////
//////    public void insertHoliday(Holiday holiday) {
//////        try (Connection connection = getConnection();
//////             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_HOLIDAY_SQL)) {
//////
//////            preparedStatement.setString(1, holiday.getHolidayName());
//////            preparedStatement.setString(2, holiday.getHolidayDate());
//////            preparedStatement.setString(3, holiday.getDescription());
//////            preparedStatement.setInt(4, holiday.getYear());  // Added year
//////            preparedStatement.setString(5, holiday.getGroupName());  // Added group name
//////            preparedStatement.executeUpdate();
//////
//////        } catch (SQLException e) {
//////            e.printStackTrace();
//////        }
//////    }
//////
//////    public List<Holiday> getAllHolidays() {
//////        List<Holiday> holidays = new ArrayList<>();
//////        try (Connection connection = getConnection();
//////             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_HOLIDAYS)) {
//////
//////            ResultSet rs = preparedStatement.executeQuery();
//////            while (rs.next()) {
//////                Holiday holiday = new Holiday();
//////                holiday.setId(rs.getInt("id"));
//////                holiday.setHolidayName(rs.getString("holiday_name"));
//////                holiday.setHolidayDate(rs.getString("holiday_date"));
//////                holiday.setDescription(rs.getString("description"));
//////                holiday.setYear(rs.getInt("year"));
//////                holiday.setGroupName(rs.getString("group_name"));
//////                holidays.add(holiday);
//////            }
//////
//////        } catch (SQLException e) {
//////            e.printStackTrace();
//////        }
//////        return holidays;
//////    }
//////
//////    public List<Holiday> getHolidaysByYear(int year) {
//////        List<Holiday> holidays = new ArrayList<>();
//////        try (Connection connection = getConnection();
//////             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_HOLIDAYS_BY_YEAR)) {
//////
//////            preparedStatement.setInt(1, year);
//////            ResultSet rs = preparedStatement.executeQuery();
//////            while (rs.next()) {
//////                Holiday holiday = new Holiday();
//////                holiday.setId(rs.getInt("id"));
//////                holiday.setHolidayName(rs.getString("holiday_name"));
//////                holiday.setHolidayDate(rs.getString("holiday_date"));
//////                holiday.setDescription(rs.getString("description"));
//////                holiday.setYear(rs.getInt("year"));
//////                holiday.setGroupName(rs.getString("group_name"));
//////                holidays.add(holiday);
//////            }
//////
//////        } catch (SQLException e) {
//////            e.printStackTrace();
//////        }
//////        return holidays;
//////    }
//////
//////    public void updateHoliday(Holiday holiday) {
//////        try (Connection connection = getConnection();
//////             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_HOLIDAY_SQL)) {
//////
//////            preparedStatement.setString(1, holiday.getHolidayName());
//////            preparedStatement.setString(2, holiday.getHolidayDate());
//////            preparedStatement.setString(3, holiday.getDescription());
//////            preparedStatement.setInt(4, holiday.getYear());
//////            preparedStatement.setString(5, holiday.getGroupName());
//////            preparedStatement.setInt(6, holiday.getId());
//////            preparedStatement.executeUpdate();
//////
//////        } catch (SQLException e) {
//////            e.printStackTrace();
//////        }
//////    }
//////
//////    public void deleteHoliday(int id) {
//////        try (Connection connection = getConnection();
//////             PreparedStatement preparedStatement = connection.prepareStatement(DELETE_HOLIDAY_SQL)) {
//////
//////            preparedStatement.setInt(1, id);
//////            preparedStatement.executeUpdate();
//////
//////        } catch (SQLException e) {
//////            e.printStackTrace();
//////        }
//////    }
//////}
//////
////
////
////
////
////
////
////
////
////
////
////
////
////
////
////
////
////
////
////
////
////
//////
//////
//////package net.javaguides.hrms.database;
//////
//////import net.javaguides.hrms.bean.Holiday;
//////
//////import java.sql.*;
//////import java.util.ArrayList;
//////import java.util.List;
//////
//////public class HolidayDao {
//////
//////    private final String jdbcURL = "jdbc:mysql://localhost:3306/hrms";
//////    private final String jdbcUsername = "root";
//////    private final String jdbcPassword = "Mysql@01";
//////
//////    private static final String INSERT_HOLIDAY_SQL = "INSERT INTO holiday_master (holiday_name, holiday_date, description, year, group_name) VALUES (?, ?, ?, ?, ?)";
//////    private static final String SELECT_ALL_HOLIDAYS = "SELECT * FROM holiday_master ORDER BY holiday_date ASC";
//////    private static final String SELECT_HOLIDAYS_BY_YEAR_AND_GROUP = "SELECT * FROM holiday_master WHERE year = ? AND group_name = ? ORDER BY holiday_date ASC";
//////    private static final String UPDATE_HOLIDAY_SQL = "UPDATE holiday_master SET holiday_name = ?, holiday_date = ?, description = ?, year = ?, group_name = ? WHERE id = ?";
//////    private static final String DELETE_HOLIDAY_SQL = "DELETE FROM holiday_master WHERE id = ?";
//////    private static final String SELECT_ALL_YEARS = "SELECT DISTINCT year FROM holiday_master ORDER BY year DESC";
//////    private static final String SELECT_ALL_GROUPS = "SELECT DISTINCT group_name FROM holiday_master ORDER BY group_name ASC";
//////
//////    protected Connection getConnection() {
//////        Connection connection = null;
//////        try {
//////            Class.forName("com.mysql.cj.jdbc.Driver");
//////            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
//////        } catch (SQLException | ClassNotFoundException e) {
//////            e.printStackTrace();
//////        }
//////        return connection;
//////    }
//////
//////    public void insertHoliday(Holiday holiday) {
//////        try (Connection connection = getConnection();
//////             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_HOLIDAY_SQL)) {
//////
//////            preparedStatement.setString(1, holiday.getHolidayName());
//////            preparedStatement.setString(2, holiday.getHolidayDate());
//////            preparedStatement.setString(3, holiday.getDescription());
//////            preparedStatement.setInt(4, holiday.getYear());
//////            preparedStatement.setString(5, holiday.getGroupName());
//////            preparedStatement.executeUpdate();
//////
//////        } catch (SQLException e) {
//////            e.printStackTrace();
//////        }
//////    }
//////
//////    public List<Holiday> getHolidaysByYearAndGroup(int year, String groupName) {
//////        List<Holiday> holidays = new ArrayList<>();
//////        try (Connection connection = getConnection();
//////             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_HOLIDAYS_BY_YEAR_AND_GROUP)) {
//////
//////            preparedStatement.setInt(1, year);
//////            preparedStatement.setString(2, groupName);
//////            ResultSet rs = preparedStatement.executeQuery();
//////
//////            while (rs.next()) {
//////                Holiday holiday = new Holiday();
//////                holiday.setId(rs.getInt("id"));
//////                holiday.setHolidayName(rs.getString("holiday_name"));
//////                holiday.setHolidayDate(rs.getString("holiday_date"));
//////                holiday.setDescription(rs.getString("description"));
//////                holiday.setYear(rs.getInt("year"));
//////                holiday.setGroupName(rs.getString("group_name"));
//////                holidays.add(holiday);
//////            }
//////
//////        } catch (SQLException e) {
//////            e.printStackTrace();
//////        }
//////        return holidays;
//////    }
//////
//////    public List<Integer> getAllYears() {
//////        List<Integer> years = new ArrayList<>();
//////        try (Connection connection = getConnection();
//////             PreparedStatement ps = connection.prepareStatement(SELECT_ALL_YEARS);
//////             ResultSet rs = ps.executeQuery()) {
//////            while (rs.next()) {
//////                years.add(rs.getInt("year"));
//////            }
//////        } catch (SQLException e) {
//////            e.printStackTrace();
//////        }
//////        return years;
//////    }
//////
//////    public List<String> getAllGroups() {
//////        List<String> groups = new ArrayList<>();
//////        try (Connection connection = getConnection();
//////             PreparedStatement ps = connection.prepareStatement(SELECT_ALL_GROUPS);
//////             ResultSet rs = ps.executeQuery()) {
//////            while (rs.next()) {
//////                groups.add(rs.getString("group_name"));
//////            }
//////        } catch (SQLException e) {
//////            e.printStackTrace();
//////        }
//////        return groups;
//////    }
//////
//////    public void updateHoliday(Holiday holiday) {
//////        try (Connection connection = getConnection();
//////             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_HOLIDAY_SQL)) {
//////
//////            preparedStatement.setString(1, holiday.getHolidayName());
//////            preparedStatement.setString(2, holiday.getHolidayDate());
//////            preparedStatement.setString(3, holiday.getDescription());
//////            preparedStatement.setInt(4, holiday.getYear());
//////            preparedStatement.setString(5, holiday.getGroupName());
//////            preparedStatement.setInt(6, holiday.getId());
//////            preparedStatement.executeUpdate();
//////
//////        } catch (SQLException e) {
//////            e.printStackTrace();
//////        }
//////    }
//////
//////    public void deleteHoliday(int id) {
//////        try (Connection connection = getConnection();
//////             PreparedStatement preparedStatement = connection.prepareStatement(DELETE_HOLIDAY_SQL)) {
//////
//////            preparedStatement.setInt(1, id);
//////            preparedStatement.executeUpdate();
//////
//////        } catch (SQLException e) {
//////            e.printStackTrace();
//////        }
//////    }
//////}
//////
////
////
////
////
////
////
////
////
////
////package net.javaguides.hrms.database;
////
////import net.javaguides.hrms.bean.Holiday;
////
////import java.sql.*;
////import java.util.ArrayList;
////import java.util.List;
////
////public class HolidayDao {
////
////    private final String jdbcURL = "jdbc:mysql://localhost:3306/hrms";
////    private final String jdbcUsername = "root";
////    private final String jdbcPassword = "Mysql@01";
////
////    private static final String INSERT_HOLIDAY_SQL = "INSERT INTO holiday_master (holiday_name, holiday_date, description, year, group_name) VALUES (?, ?, ?, ?, ?)";
////    private static final String SELECT_ALL_HOLIDAYS = "SELECT * FROM holiday_master ORDER BY holiday_date ASC";
////    private static final String SELECT_HOLIDAYS_BY_YEAR_AND_GROUP = "SELECT * FROM holiday_master WHERE year = ? AND group_name = ? ORDER BY holiday_date ASC";
////    private static final String SELECT_HOLIDAYS_BY_YEAR = "SELECT * FROM holiday_master WHERE year = ? ORDER BY holiday_date ASC";
////    private static final String SELECT_HOLIDAY_BY_ID = "SELECT * FROM holiday_master WHERE id = ?";
////    private static final String UPDATE_HOLIDAY_SQL = "UPDATE holiday_master SET holiday_name = ?, holiday_date = ?, description = ?, year = ?, group_name = ? WHERE id = ?";
////    private static final String DELETE_HOLIDAY_SQL = "DELETE FROM holiday_master WHERE id = ?";
////    private static final String SELECT_ALL_YEARS = "SELECT DISTINCT year FROM holiday_master ORDER BY year DESC";
////    private static final String SELECT_ALL_GROUPS = "SELECT DISTINCT group_name FROM holiday_master ORDER BY group_name ASC";
////
////    protected Connection getConnection() {
////        try {
////            Class.forName("com.mysql.cj.jdbc.Driver");
////            return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
////        } catch (SQLException | ClassNotFoundException e) {
////            e.printStackTrace(); // Ideally log this
////            return null;
////        }
////    }
////
////    public void insertHoliday(Holiday holiday) {
////        try (Connection connection = getConnection();
////             PreparedStatement ps = connection.prepareStatement(INSERT_HOLIDAY_SQL)) {
////
////            ps.setString(1, holiday.getHolidayName());
////            ps.setString(2, holiday.getHolidayDate());
////            ps.setString(3, holiday.getDescription());
////            ps.setInt(4, holiday.getYear());
////            ps.setString(5, holiday.getGroupName());
////            ps.executeUpdate();
////
////        } catch (SQLException e) {
////            e.printStackTrace();
////        }
////    }
////
////    public List<Holiday> getHolidaysByYearAndGroup(int year, String groupName) {
////        List<Holiday> holidays = new ArrayList<>();
////        try (Connection connection = getConnection();
////             PreparedStatement ps = connection.prepareStatement(SELECT_HOLIDAYS_BY_YEAR_AND_GROUP)) {
////
////            ps.setInt(1, year);
////            ps.setString(2, groupName);
////            ResultSet rs = ps.executeQuery();
////
////            while (rs.next()) {
////                holidays.add(mapResultSetToHoliday(rs));
////            }
////
////        } catch (SQLException e) {
////            e.printStackTrace();
////        }
////        return holidays;
////    }
////
////    public List<Holiday> getHolidaysByYear(int year) {
////        List<Holiday> holidays = new ArrayList<>();
////        try (Connection connection = getConnection();
////             PreparedStatement ps = connection.prepareStatement(SELECT_HOLIDAYS_BY_YEAR)) {
////
////            ps.setInt(1, year);
////            ResultSet rs = ps.executeQuery();
////
////            while (rs.next()) {
////                holidays.add(mapResultSetToHoliday(rs));
////            }
////
////        } catch (SQLException e) {
////            e.printStackTrace();
////        }
////        return holidays;
////    }
////
////    public Holiday getHolidayById(int id) {
////        Holiday holiday = null;
////        try (Connection connection = getConnection();
////             PreparedStatement ps = connection.prepareStatement(SELECT_HOLIDAY_BY_ID)) {
////
////            ps.setInt(1, id);
////            ResultSet rs = ps.executeQuery();
////
////            if (rs.next()) {
////                holiday = mapResultSetToHoliday(rs);
////            }
////
////        } catch (SQLException e) {
////            e.printStackTrace();
////        }
////        return holiday;
////    }
////
////    public List<Integer> getAllYears() {
////        List<Integer> years = new ArrayList<>();
////        try (Connection connection = getConnection();
////             PreparedStatement ps = connection.prepareStatement(SELECT_ALL_YEARS);
////             ResultSet rs = ps.executeQuery()) {
////
////            while (rs.next()) {
////                years.add(rs.getInt("year"));
////            }
////
////        } catch (SQLException e) {
////            e.printStackTrace();
////        }
////        return years;
////    }
////
////    public List<String> getAllGroups() {
////        List<String> groups = new ArrayList<>();
////        try (Connection connection = getConnection();
////             PreparedStatement ps = connection.prepareStatement(SELECT_ALL_GROUPS);
////             ResultSet rs = ps.executeQuery()) {
////
////            while (rs.next()) {
////                groups.add(rs.getString("group_name"));
////            }
////
////        } catch (SQLException e) {
////            e.printStackTrace();
////        }
////        return groups;
////    }
////
////    public void updateHoliday(Holiday holiday) {
////        try (Connection connection = getConnection();
////             PreparedStatement ps = connection.prepareStatement(UPDATE_HOLIDAY_SQL)) {
////
////            ps.setString(1, holiday.getHolidayName());
////            ps.setString(2, holiday.getHolidayDate());
////            ps.setString(3, holiday.getDescription());
////            ps.setInt(4, holiday.getYear());
////            ps.setString(5, holiday.getGroupName());
////            ps.setInt(6, holiday.getId());
////            ps.executeUpdate();
////
////        } catch (SQLException e) {
////            e.printStackTrace();
////        }
////    }
////
////    public void deleteHoliday(int id) {
////        try (Connection connection = getConnection();
////             PreparedStatement ps = connection.prepareStatement(DELETE_HOLIDAY_SQL)) {
////
////            ps.setInt(1, id);
////            ps.executeUpdate();
////
////        } catch (SQLException e) {
////            e.printStackTrace();
////        }
////    }
////
////    // Reusable mapper method
////    private Holiday mapResultSetToHoliday(ResultSet rs) throws SQLException {
////        Holiday holiday = new Holiday();
////        holiday.setId(rs.getInt("id"));
////        holiday.setHolidayName(rs.getString("holiday_name"));
////        holiday.setHolidayDate(rs.getString("holiday_date"));
////        holiday.setDescription(rs.getString("description"));
////        holiday.setYear(rs.getInt("year"));
////        holiday.setGroupName(rs.getString("group_name"));
////        return holiday;
////    }
////}
//
//
//
//
//
//
//
//
//
//
//
//
//
//package net.javaguides.hrms.database;
//
//import net.javaguides.hrms.bean.Holiday;
//
//import java.sql.*;
//import java.util.*;
//
//public class HolidayDao {
//    private final String jdbcURL = "jdbc:mysql://localhost:3306/hrms";
//    private final String jdbcUsername = "root";
//    private final String jdbcPassword = "Mysql@01";
//
//    private static final String INSERT_SQL = "INSERT INTO holiday_master (name, date, description, group_id) VALUES (?, ?, ?, ?)";
//    private static final String UPDATE_SQL = "UPDATE holiday_master SET name=?, date=?, description=? WHERE id=?";
//    private static final String DELETE_SQL = "DELETE FROM holiday_master WHERE id=?";
//    private static final String SELECT_BY_GROUP = "SELECT * FROM holiday_master WHERE group_id=? ORDER BY date";
//    private static final String SELECT_BY_ID = "SELECT * FROM holiday_master WHERE id=?";
//    private static final String SELECT_BY_GROUP_AND_YEAR = "SELECT * FROM holiday_master WHERE group_id=? AND YEAR(date)=? ORDER BY date";
//
//    // Get the database connection
//    protected Connection getConnection() throws SQLException {
//        return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
//    }
//
//    // Get holidays by group ID and optionally filter by year
//    public List<Holiday> getHolidaysByGroup(int groupId, Integer year) {
//        List<Holiday> list = new ArrayList<>();
//        String query = (year != null && year != 0) ? SELECT_BY_GROUP_AND_YEAR : SELECT_BY_GROUP;
//
//        try (Connection conn = getConnection();
//             PreparedStatement ps = conn.prepareStatement(query)) {
//            ps.setInt(1, groupId);
//            if (year != null && year != 0) ps.setInt(2, year);
//            ResultSet rs = ps.executeQuery();
//            while (rs.next()) {
//                list.add(new Holiday(
//                        rs.getInt("id"),
//                        rs.getString("name"),
//                        rs.getDate("date"),
//                        rs.getString("description"),
//                        rs.getInt("group_id")
//                ));
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return list;
//    }
//
//    // Get a holiday by its ID
//    public Holiday getHolidayById(int id) {
//        try (Connection conn = getConnection();
//             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID)) {
//            ps.setInt(1, id);
//            ResultSet rs = ps.executeQuery();
//            if (rs.next()) {
//                return new Holiday(
//                    rs.getInt("id"),
//                    rs.getString("name"),
//                    rs.getDate("date"),
//                    rs.getString("description"),
//                    rs.getInt("group_id")
//                );
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return null;
//    }
//
//    // Save a holiday (insert or update depending on the holiday ID)
//    public void saveHoliday(Holiday h) {
//        try (Connection conn = getConnection()) {
//            if (h.getId() > 0) {
//                // Update the holiday
//                try (PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {
//                    ps.setString(1, h.getName());
//                    ps.setDate(2, h.getDate());
//                    ps.setString(3, h.getDescription());
//                    ps.setInt(4, h.getId());
//                    ps.executeUpdate();
//                }
//            } else {
//                // Insert a new holiday
//                try (PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {
//                    ps.setString(1, h.getName());
//                    ps.setDate(2, h.getDate());
//                    ps.setString(3, h.getDescription());
//                    ps.setInt(4, h.getGroupId());
//                    ps.executeUpdate();
//                }
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }
//
//    // Delete a holiday by its ID
//    public void deleteHoliday(int id) {
//        try (Connection conn = getConnection();
//             PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {
//            ps.setInt(1, id);
//            ps.executeUpdate();
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }
//}






















package net.javaguides.hrms.database;

import net.javaguides.hrms.bean.Holiday;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HolidayDao {
    private Connection conn;

    public HolidayDao(Connection conn) {
        this.conn = conn;
    }

    // Insert a new holiday
    public void insertHoliday(Holiday holiday) throws SQLException {
        String sql = "INSERT INTO holidays (title, date, description) VALUES (?, ?, ?)";
        PreparedStatement statement = conn.prepareStatement(sql);
        statement.setString(1, holiday.getTitle());
        statement.setDate(2, new java.sql.Date(holiday.getDate().getTime()));
        statement.setString(3, holiday.getDescription());
        statement.executeUpdate();
    }

    // Select all holidays
    public List<Holiday> selectAllHolidays() throws SQLException {
        List<Holiday> holidays = new ArrayList<>();
        String sql = "SELECT * FROM holidays ORDER BY date ASC";
        Statement statement = conn.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);

        while (resultSet.next()) {
            int id = resultSet.getInt("id");
            String title = resultSet.getString("title");
            Date date = resultSet.getDate("date");
            String description = resultSet.getString("description");

            Holiday holiday = new Holiday(id, title, date, description);
            holidays.add(holiday);
        }
        return holidays;
    }

    // Delete holiday by ID
    public boolean deleteHoliday(int id) throws SQLException {
        String sql = "DELETE FROM holidays WHERE id = ?";
        PreparedStatement statement = conn.prepareStatement(sql);
        statement.setInt(1, id);
        return statement.executeUpdate() > 0;
    }

    // NEW: Update an existing holiday
    public boolean updateHoliday(Holiday holiday) throws SQLException {
        String sql = "UPDATE holidays SET title = ?, date = ?, description = ? WHERE id = ?";
        PreparedStatement statement = conn.prepareStatement(sql);
        statement.setString(1, holiday.getTitle());
        statement.setDate(2, new java.sql.Date(holiday.getDate().getTime()));
        statement.setString(3, holiday.getDescription());
        statement.setInt(4, holiday.getId());

        return statement.executeUpdate() > 0;
    }
    
 // Fetch distinct years from holidays table
    public List<Integer> getAllYears() throws SQLException {
        List<Integer> years = new ArrayList<>();
        String sql = "SELECT DISTINCT YEAR(date) as year FROM holidays ORDER BY year DESC";
        Statement statement = conn.createStatement();
        ResultSet rs = statement.executeQuery(sql);
        while (rs.next()) {
            years.add(rs.getInt("year"));
        }
        return years;
    }

}
