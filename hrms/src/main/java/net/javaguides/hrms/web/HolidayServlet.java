////package net.javaguides.hrms.web;
////
////import net.javaguides.hrms.bean.Holiday;
////import net.javaguides.hrms.database.HolidayDao;
////
////import javax.servlet.ServletException;
////import javax.servlet.annotation.WebServlet;
////import javax.servlet.http.*;
////import java.io.IOException;
////import java.sql.SQLException;
////import java.util.List;
////
////@WebServlet("/holiday")
////public class HolidayServlet extends HttpServlet {
////    private static final long serialVersionUID = 1L;
////    private HolidayDao holidayDao;
////
////    // Initialize HolidayDao
////    public void init() {
////        holidayDao = new HolidayDao();
////    }
////
////    // Handles POST requests (Add, Edit, Delete)
////    protected void doPost(HttpServletRequest request, HttpServletResponse response)
////            throws ServletException, IOException {
////        String action = request.getParameter("action");
////
////        try {
////            switch (action) {
////                case "add":
////                    insertHoliday(request, response);
////                    break;
////                case "edit":
////                    updateHoliday(request, response);
////                    break;
////                case "delete":
////                    deleteHoliday(request, response);
////                    break;
////                default:
////                    listHolidays(request, response, request.getParameter("year"));
////                    break;
////            }
////        } catch (Exception e) {
////            // Log the exception and show a user-friendly message
////            e.printStackTrace();
////            request.setAttribute("errorMessage", "An error occurred while processing your request.");
////            request.getRequestDispatcher("holiday-master.jsp").forward(request, response);
////        }
////    }
////
////    // Handles GET requests (Fetch the list of holidays)
////    protected void doGet(HttpServletRequest request, HttpServletResponse response)
////            throws ServletException, IOException {
////        try {
////            String yearParam = request.getParameter("year");
////            if (yearParam == null) {
////                yearParam = String.valueOf(java.time.Year.now().getValue());  // Default to current year if no year is provided
////            }
////            request.setAttribute("selectedYear", yearParam);  // Pass the selected year to the JSP
////            listHolidays(request, response, yearParam);  // Pass the year parameter here
////        } catch (Exception e) {
////            // Log the exception and show a user-friendly message
////            e.printStackTrace();
////            request.setAttribute("errorMessage", "An error occurred while retrieving the holidays.");
////            request.getRequestDispatcher("holiday-master.jsp").forward(request, response);
////        }
////    }
////
////    // Fetch the holidays for the given year
////    private void listHolidays(HttpServletRequest request, HttpServletResponse response, String year)
////            throws SQLException, IOException, ServletException {
////        try {
////            List<Holiday> holidays = holidayDao.getHolidaysByYear(Integer.parseInt(year));  // Get holidays for the selected year
////            request.setAttribute("holidayList", holidays);
////            request.getRequestDispatcher("holiday-master.jsp").forward(request, response);  // Forward to the JSP
////        } catch (Exception e) {
////            e.printStackTrace();
////            request.setAttribute("errorMessage", "An error occurred while retrieving the holidays.");
////            request.getRequestDispatcher("holiday-master.jsp").forward(request, response);
////        }
////    }
////
////    // Insert a new holiday into the database
////    private void insertHoliday(HttpServletRequest request, HttpServletResponse response)
////            throws SQLException, IOException {
////        String name = request.getParameter("holidayName");
////        String date = request.getParameter("holidayDate");
////        String desc = request.getParameter("description");
////        int year = Integer.parseInt(request.getParameter("year")); // get year
////        String groupName = request.getParameter("groupName"); // get group_name
////
////        
////        
////
////        Holiday h = new Holiday();
////        h.setHolidayName(name);
////        h.setHolidayDate(date);
////        h.setDescription(desc);
////        
////        h.setYear(year);               // Add this
////        h.setGroupName(groupName);     // Add this
////
////
////        holidayDao.insertHoliday(h);
////        response.sendRedirect("holiday");
////    }
////
////    // Update an existing holiday in the database
////    private void updateHoliday(HttpServletRequest request, HttpServletResponse response)
////            throws SQLException, IOException {
////        int id = Integer.parseInt(request.getParameter("id"));
////        String name = request.getParameter("holidayName");
////        String date = request.getParameter("holidayDate");
////        String desc = request.getParameter("description");
////        int year = Integer.parseInt(request.getParameter("year")); // get year
////        String groupName = request.getParameter("groupName"); // get group_name
////
////        Holiday h = new Holiday();
////        h.setId(id);
////        h.setHolidayName(name);
////        h.setHolidayDate(date);
////        h.setDescription(desc);
////        h.setYear(year);
////        h.setGroupName(groupName);
////
////        holidayDao.updateHoliday(h);
////        response.sendRedirect("holiday");
////    }
////
////
////    // Delete a holiday from the database
////    private void deleteHoliday(HttpServletRequest request, HttpServletResponse response)
////            throws SQLException, IOException {
////        int id = Integer.parseInt(request.getParameter("id"));
////        holidayDao.deleteHoliday(id);
////        response.sendRedirect("holiday");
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
////
////
////
////package net.javaguides.hrms.web;
////
////import net.javaguides.hrms.bean.Holiday;
////import net.javaguides.hrms.database.HolidayDao;
////
////import javax.servlet.ServletException;
////import javax.servlet.annotation.WebServlet;
////import javax.servlet.http.*;
////import java.io.IOException;
////import java.sql.SQLException;
////import java.util.List;
////
////@WebServlet("/holiday")
////public class HolidayServlet extends HttpServlet {
////    private static final long serialVersionUID = 1L;
////    private HolidayDao holidayDao;
////
////    // Initialize HolidayDao
////    public void init() {
////        holidayDao = new HolidayDao();
////    }
////
////    // Handles POST requests (Add, Edit, Delete)
////    protected void doPost(HttpServletRequest request, HttpServletResponse response)
////            throws ServletException, IOException {
////        String action = request.getParameter("action");
////
////        try {
////            switch (action) {
////                case "add":
////                    insertHoliday(request, response);
////                    break;
////                case "edit":
////                    updateHoliday(request, response);
////                    break;
////                case "delete":
////                    deleteHoliday(request, response);
////                    break;
////                default:
////                    listHolidays(request, response, request.getParameter("year"), request.getParameter("group"));
////                    break;
////            }
////        } catch (Exception e) {
////            // Log the exception and show a user-friendly message
////            e.printStackTrace();
////            request.setAttribute("errorMessage", "An error occurred while processing your request.");
////            request.getRequestDispatcher("holiday-master.jsp").forward(request, response);
////        }
////    }
////
////    // Handles GET requests (Fetch the list of holidays)
////    protected void doGet(HttpServletRequest request, HttpServletResponse response)
////            throws ServletException, IOException {
////        try {
////            String yearParam = request.getParameter("year");
////            String groupParam = request.getParameter("group");
////
////            if (yearParam == null) {
////                yearParam = String.valueOf(java.time.Year.now().getValue());  // Default to current year if no year is provided
////            }
////            if (groupParam == null) {
////                groupParam = "";  // Default to empty string if no group is provided
////            }
////
////            request.setAttribute("selectedYear", yearParam);  // Pass the selected year to the JSP
////            request.setAttribute("selectedGroup", groupParam);  // Pass the selected group to the JSP
////            listHolidays(request, response, yearParam, groupParam);  // Pass the year and group parameters here
////        } catch (Exception e) {
////            // Log the exception and show a user-friendly message
////            e.printStackTrace();
////            request.setAttribute("errorMessage", "An error occurred while retrieving the holidays.");
////            request.getRequestDispatcher("holiday-master.jsp").forward(request, response);
////        }
////    }
////
////    // Fetch the holidays for the given year and group
////    private void listHolidays(HttpServletRequest request, HttpServletResponse response, String year, String group)
////            throws SQLException, IOException, ServletException {
////        try {
////            List<Holiday> holidays;
////            if (!group.isEmpty()) {
////                holidays = holidayDao.getHolidaysByYearAndGroup(Integer.parseInt(year), group);  // Get holidays by year and group
////            } else {
////                holidays = holidayDao.getHolidaysByYear(Integer.parseInt(year));  // Get holidays for the selected year if no group is selected
////            }
////            request.setAttribute("holidayList", holidays);
////            request.getRequestDispatcher("holiday-master.jsp").forward(request, response);  // Forward to the JSP
////        } catch (Exception e) {
////            e.printStackTrace();
////            request.setAttribute("errorMessage", "An error occurred while retrieving the holidays.");
////            request.getRequestDispatcher("holiday-master.jsp").forward(request, response);
////        }
////    }
////
////    // Insert a new holiday into the database
////    private void insertHoliday(HttpServletRequest request, HttpServletResponse response)
////            throws SQLException, IOException {
////        String name = request.getParameter("holidayName");
////        String date = request.getParameter("holidayDate");
////        String desc = request.getParameter("description");
////        int year = Integer.parseInt(request.getParameter("year")); // get year
////        String groupName = request.getParameter("groupName"); // get group_name
////
////        Holiday h = new Holiday();
////        h.setHolidayName(name);
////        h.setHolidayDate(date);
////        h.setDescription(desc);
////        h.setYear(year);
////        h.setGroupName(groupName);
////
////        holidayDao.insertHoliday(h);
////        response.sendRedirect("holiday");
////    }
////
////    // Update an existing holiday in the database
////    private void updateHoliday(HttpServletRequest request, HttpServletResponse response)
////            throws SQLException, IOException {
////        int id = Integer.parseInt(request.getParameter("id"));
////        String name = request.getParameter("holidayName");
////        String date = request.getParameter("holidayDate");
////        String desc = request.getParameter("description");
////        int year = Integer.parseInt(request.getParameter("year")); // get year
////        String groupName = request.getParameter("groupName"); // get group_name
////
////        Holiday h = new Holiday();
////        h.setId(id);
////        h.setHolidayName(name);
////        h.setHolidayDate(date);
////        h.setDescription(desc);
////        h.setYear(year);
////        h.setGroupName(groupName);
////
////        holidayDao.updateHoliday(h);
////        response.sendRedirect("holiday");
////    }
////
////    // Delete a holiday from the database
////    private void deleteHoliday(HttpServletRequest request, HttpServletResponse response)
////            throws SQLException, IOException {
////        int id = Integer.parseInt(request.getParameter("id"));
////        holidayDao.deleteHoliday(id);
////        response.sendRedirect("holiday");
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
//
//package net.javaguides.hrms.web;
//
//import net.javaguides.hrms.bean.Holiday;
//import net.javaguides.hrms.database.HolidayDao;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.*;
//import java.io.IOException;
//import java.sql.SQLException;
//import java.util.List;
//
//@WebServlet("/holiday")
//public class HolidayServlet extends HttpServlet {
//    private static final long serialVersionUID = 1L;
//    private HolidayDao holidayDao;
//
//    // Initialize HolidayDao
//    public void init() {
//        holidayDao = new HolidayDao();
//    }
//
//    // Handles POST requests (Add, Edit, Delete)
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        String action = request.getParameter("action");
//
//        try {
//            switch (action) {
//                case "add":
//                    insertHoliday(request, response);
//                    break;
//                case "edit":
//                    updateHoliday(request, response);
//                    break;
//                case "delete":
//                    deleteHoliday(request, response);
//                    break;
//                default:
//                    listHolidays(request, response, request.getParameter("year"), request.getParameter("groupName"));
//                    break;
//            }
//        } catch (Exception e) {
//            // Log the exception and show a user-friendly message
//            e.printStackTrace();
//            request.setAttribute("errorMessage", "An error occurred while processing your request.");
//            request.getRequestDispatcher("holiday-master.jsp").forward(request, response);
//        }
//    }
//
//    // Handles GET requests (Fetch the list of holidays)
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        try {
//            String yearParam = request.getParameter("year");
//            String groupParam = request.getParameter("groupName");
//            if (yearParam == null) {
//                yearParam = String.valueOf(java.time.Year.now().getValue());  // Default to current year if no year is provided
//            }
//            request.setAttribute("selectedYear", yearParam);  // Pass the selected year to the JSP
//            request.setAttribute("selectedGroup", groupParam); // Pass the selected group to the JSP
//            listHolidays(request, response, yearParam, groupParam);  // Pass both year and group parameters here
//        } catch (Exception e) {
//            // Log the exception and show a user-friendly message
//            e.printStackTrace();
//            request.setAttribute("errorMessage", "An error occurred while retrieving the holidays.");
//            request.getRequestDispatcher("holiday-master.jsp").forward(request, response);
//        }
//    }
//
//    // Fetch the holidays for the given year and group
//    private void listHolidays(HttpServletRequest request, HttpServletResponse response, String year, String group)
//            throws SQLException, IOException, ServletException {
//        try {
//            List<Holiday> holidays;
//            if (group != null && !group.isEmpty()) {
//                holidays = holidayDao.getHolidaysByYearAndGroup(Integer.parseInt(year), group);  // Use getHolidaysByYearAndGroup
//            } else {
//                holidays = holidayDao.getHolidaysByYear(Integer.parseInt(year));  // Use getHolidaysByYear
//            }
//            request.setAttribute("holidayList", holidays);
//            request.getRequestDispatcher("holiday-master.jsp").forward(request, response);  // Forward to the JSP
//        } catch (Exception e) {
//            e.printStackTrace();
//            request.setAttribute("errorMessage", "An error occurred while retrieving the holidays.");
//            request.getRequestDispatcher("holiday-master.jsp").forward(request, response);
//        }
//    }
//
//    // Insert a new holiday into the database
//    private void insertHoliday(HttpServletRequest request, HttpServletResponse response)
//            throws SQLException, IOException {
//        String name = request.getParameter("holidayName");
//        String date = request.getParameter("holidayDate");
//        String desc = request.getParameter("description");
//        int year = Integer.parseInt(request.getParameter("year")); // get year
//        String groupName = request.getParameter("groupName"); // get group_name
//
//        Holiday h = new Holiday();
//        h.setHolidayName(name);
//        h.setHolidayDate(date);
//        h.setDescription(desc);
//        h.setYear(year);
//        h.setGroupName(groupName);
//
//        holidayDao.insertHoliday(h);
//        response.sendRedirect("holiday");
//    }
//
//    // Update an existing holiday in the database
//    private void updateHoliday(HttpServletRequest request, HttpServletResponse response)
//            throws SQLException, IOException {
//        int id = Integer.parseInt(request.getParameter("id"));
//        String name = request.getParameter("holidayName");
//        String date = request.getParameter("holidayDate");
//        String desc = request.getParameter("description");
//        int year = Integer.parseInt(request.getParameter("year")); // get year
//        String groupName = request.getParameter("groupName"); // get group_name
//
//        Holiday h = new Holiday();
//        h.setId(id);
//        h.setHolidayName(name);
//        h.setHolidayDate(date);
//        h.setDescription(desc);
//        h.setYear(year);
//        h.setGroupName(groupName);
//
//        holidayDao.updateHoliday(h);
//        response.sendRedirect("holiday");
//    }
//
//    // Delete a holiday from the database
//    private void deleteHoliday(HttpServletRequest request, HttpServletResponse response)
//            throws SQLException, IOException {
//        int id = Integer.parseInt(request.getParameter("id"));
//        holidayDao.deleteHoliday(id);
//        response.sendRedirect("holiday");
//    }
//}



//
//package net.javaguides.hrms.web;
//
//import javax.servlet.*;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.*;
//
//import java.io.IOException;
//import java.sql.Date;
//import net.javaguides.hrms.bean.Holiday;
//import net.javaguides.hrms.database.HolidayDao;
//
//@WebServlet("/holiday")
//public class HolidayServlet extends HttpServlet {
//    private HolidayDao holidayDao;
//
//    @Override
//    public void init() {
//        holidayDao = new HolidayDao();
//    }
//
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        String action = request.getParameter("action");
//
//        if ("add".equalsIgnoreCase(action) || "edit".equalsIgnoreCase(action)) {
//            String name = request.getParameter("holidayName");
//            Date date = Date.valueOf(request.getParameter("holidayDate"));
//            String description = request.getParameter("holidayDescription");
//            int groupId = Integer.parseInt(request.getParameter("groupId"));
//            int id = request.getParameter("holidayId") != null ? Integer.parseInt(request.getParameter("holidayId")) : 0;
//
//            Holiday holiday = new Holiday(id, name, date, description, groupId);
//            holidayDao.saveHoliday(holiday);
//        } else if ("delete".equalsIgnoreCase(action)) {
//            int id = Integer.parseInt(request.getParameter("holidayId"));
//            holidayDao.deleteHoliday(id);
//        }
//
//        response.sendRedirect("holiday-master.jsp?groupId=" + request.getParameter("groupId"));
//    }
//}
package net.javaguides.hrms.web;

import net.javaguides.hrms.database.HolidayDao;
import net.javaguides.hrms.bean.Holiday;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.text.SimpleDateFormat;

@WebServlet("/holiday")
public class HolidayServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private HolidayDao holidayDao;

    // Initialize the connection and DAO object
    public void init() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hrms", "root", "Mysql@01");
            holidayDao = new HolidayDao(conn);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Handle POST requests (mostly redirecting to the doGet method for processing)
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    // Handle GET requests with different actions (list, new, insert, delete, update)
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        try {
            if (action == null) {
                // Default action: list holidays
                listHolidays(request, response);
            } else {
                switch (action) {
                    case "new":
                        showNewForm(request, response);
                        break;
                    case "insert":
                        insertHoliday(request, response);
                        break;
                    case "delete":
                        deleteHoliday(request, response);
                        break;
                    case "update":
                        updateHoliday(request, response);
                        break;
                    case "view":
                        // Handle viewing the holiday list specifically for employees
                        listHolidays(request, response);
                        break;
                    default:
                        listHolidays(request, response);
                        break;
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            throw new ServletException(ex);
        }
    }

    // List all holidays in the database and forward to the corresponding JSP
    private void listHolidays(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException, ServletException {
        // Get the list of holidays from the database
        request.setAttribute("listHolidays", holidayDao.selectAllHolidays());
        request.setAttribute("yearsList", holidayDao.getAllYears());  // To get the list of years for filtering (if required)

        // Check if action is "view", which will forward to employee-specific view
        String action = request.getParameter("action");
        if ("view".equals(action)) {
            // If the action is 'view', forward to the 'employee-holiday-view.jsp' page
            RequestDispatcher dispatcher = request.getRequestDispatcher("employee-holiday-view.jsp");
            dispatcher.forward(request, response);
        } else {
            // Default: holiday-list.jsp page
            RequestDispatcher dispatcher = request.getRequestDispatcher("holiday-list.jsp");
            dispatcher.forward(request, response);
        }
    }

    // Show the form to add a new holiday
    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("add-holiday.jsp");
        dispatcher.forward(request, response);
    }

    // Insert a new holiday into the database
    private void insertHoliday(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        try {
            String title = request.getParameter("title");
            String dateStr = request.getParameter("date");
            String description = request.getParameter("description");

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            java.util.Date parsedDate = sdf.parse(dateStr);

            Holiday newHoliday = new Holiday();
            newHoliday.setTitle(title);
            newHoliday.setDate(parsedDate);
            newHoliday.setDescription(description);

            holidayDao.insertHoliday(newHoliday);
            response.sendRedirect("holiday?action=list"); // Redirect to the list of holidays after insertion
        } catch (Exception e) {
            e.printStackTrace();
            throw new SQLException("Error inserting holiday.");
        }
    }

    // Delete an existing holiday from the database
    private void deleteHoliday(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        holidayDao.deleteHoliday(id);
        response.sendRedirect("holiday?action=list"); // Redirect to the list of holidays after deletion
    }

    // Update an existing holiday in the database
    private void updateHoliday(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String title = request.getParameter("title");
            String dateStr = request.getParameter("date");
            String description = request.getParameter("description");

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            java.util.Date parsedDate = sdf.parse(dateStr);

            Holiday holiday = new Holiday();
            holiday.setId(id);
            holiday.setTitle(title);
            holiday.setDate(parsedDate);
            holiday.setDescription(description);

            holidayDao.updateHoliday(holiday);
            response.sendRedirect("holiday?action=list"); // Redirect to the list of holidays after update
        } catch (Exception e) {
            e.printStackTrace();
            throw new SQLException("Error updating holiday.");
        }
    }
}
