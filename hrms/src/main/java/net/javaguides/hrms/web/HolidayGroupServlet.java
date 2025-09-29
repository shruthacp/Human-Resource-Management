package net.javaguides.hrms.web;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import net.javaguides.hrms.database.HolidayGroupDao;

@WebServlet("/HolidayGroupServlet")
public class HolidayGroupServlet extends HttpServlet {
    private HolidayGroupDao groupDao;

    @Override
    public void init() {
        groupDao = new HolidayGroupDao();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        HttpSession session = request.getSession();

        boolean success = false;
        String message = "";

        if ("add".equalsIgnoreCase(action)) {
            String name = request.getParameter("groupName");
            success = groupDao.insertGroup(name);
            message = success ? "Group added successfully." : "Failed to add group.";
        } else if ("edit".equalsIgnoreCase(action)) {
            int id = Integer.parseInt(request.getParameter("groupId"));
            String name = request.getParameter("groupName");
            success = groupDao.updateGroup(id, name);
            message = success ? "Group updated successfully." : "Failed to update group.";
        } else if ("delete".equalsIgnoreCase(action)) {
            int id = Integer.parseInt(request.getParameter("groupId"));
            success = groupDao.deleteGroup(id);
            message = success ? "Group deleted successfully." : "Failed to delete group.";
        }

        session.setAttribute("message", message);
        response.sendRedirect("holiday-master.jsp");
    }
}
