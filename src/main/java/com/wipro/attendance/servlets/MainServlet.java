package com.wipro.attendance.servlets;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.wipro.attendance.bean.AttendanceBean;
import com.wipro.attendance.service.Administrator;
@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private Administrator admin = new Administrator();
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String operation = request.getParameter("operation");
        try {
            if ("newRecord".equals(operation)) {
                String result = addRecord(request);

                if ("FAIL".equals(result) || "INVALID INPUT".equals(result) || "INVALID NAME".equals(result)
                        || "INVALID STATUS".equals(result) || "ALREADY EXISTS".equals(result)) {
                    response.sendRedirect("error.html");
                } else {
                    response.sendRedirect("success.html");
                }

            } else if ("viewRecord".equals(operation)) {
                AttendanceBean bean = viewRecord(request);
                request.setAttribute("attendance", bean);
                RequestDispatcher rd = request.getRequestDispatcher("displayAttendance.jsp");
                rd.forward(request, response);
            } else if ("viewAllRecords".equals(operation)) {
                List<AttendanceBean> list = viewAllRecords(request);
                request.setAttribute("attendanceList", list);
                RequestDispatcher rd = request.getRequestDispatcher("displayAllAttendance.jsp");
                rd.forward(request, response);
            } else {
                response.sendRedirect("error.html");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.html");
        }
    }
    public String addRecord(HttpServletRequest request) throws Exception {
        AttendanceBean bean = new AttendanceBean();

        bean.setPersonName(request.getParameter("personName"));
        bean.setStatus(request.getParameter("status"));
        bean.setRemarks(request.getParameter("remarks"));
        String dateStr = request.getParameter("attendanceDate");
        bean.setAttendanceDate(new SimpleDateFormat("yyyy-MM-dd").parse(dateStr));
        return admin.addRecord(bean);
    }
    public AttendanceBean viewRecord(HttpServletRequest request) throws Exception {
        String personName = request.getParameter("personName");
        String dateStr = request.getParameter("attendanceDate");
        java.util.Date date = new SimpleDateFormat("yyyy-MM-dd").parse(dateStr);
        return admin.viewRecord(personName, date);
    }
    public List<AttendanceBean> viewAllRecords(HttpServletRequest request) {
        return admin.viewAllRecords();
    }
}
