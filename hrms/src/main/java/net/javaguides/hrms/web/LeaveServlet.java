package net.javaguides.hrms.web;

import net.javaguides.hrms.bean.Leave;
import net.javaguides.hrms.database.LeaveDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/LeaveServlet")
public class LeaveServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private LeaveDao leaveDAO;

    @Override
    public void init() {
        leaveDAO = new LeaveDao();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String actionType = request.getParameter("actionType");

        String leaveCode = request.getParameter("leaveCode");
        String leaveType = request.getParameter("leaveType");
        String description = request.getParameter("description");
        int noOfDays = Integer.parseInt(request.getParameter("noOfDays"));

        Leave leave = new Leave();
        leave.setLeaveCode(leaveCode);
        leave.setLeaveType(leaveType);
        leave.setDescription(description);
        leave.setNoOfDays(noOfDays);

        String message = "";

        try {
            if ("Add".equalsIgnoreCase(actionType)) {
                boolean exists = leaveDAO.getLeaveByCode(leaveCode) != null;
                if (exists) {
                    message = "Leave Code already exists!";
                } else {
                    leaveDAO.insertLeave(leave);
                    message = "Leave added successfully!";
                }
            } else if ("Modify".equalsIgnoreCase(actionType)) {
                leaveDAO.updateLeave(leave);
                message = "Leave updated successfully!";
            } else {
                message = "Invalid action!";
            }
        } catch (Exception e) {
            e.printStackTrace();
            message = "Error: " + e.getMessage();
        }

        request.setAttribute("leave", leave);
        request.setAttribute("mode", actionType);
        request.setAttribute("message", message);
        request.getRequestDispatcher("leave-master.jsp").forward(request, response);
    }
}
