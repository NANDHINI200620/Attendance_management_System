package com.wipro.attendance.service;

import java.util.Date;
import java.util.List;

import com.wipro.attendance.bean.AttendanceBean;
import com.wipro.attendance.dao.AttendanceDAO;
import com.wipro.attendance.util.InvalidInputException;
public class Administrator {
    private AttendanceDAO attendanceDAO = new AttendanceDAO();
    public String addRecord(AttendanceBean bean) {
        try {
            if (bean == null ||
                bean.getPersonName() == null ||
                bean.getStatus() == null ||
                bean.getAttendanceDate() == null) {
                throw new InvalidInputException();
            }
            if (bean.getPersonName().length() < 2)
                return "INVALID NAME";
            if (!(bean.getStatus().equals("Present") ||
                  bean.getStatus().equals("Absent")))
                return "INVALID STATUS";
            if (attendanceDAO.recordExists(
                    bean.getPersonName(),
                    bean.getAttendanceDate()))
                return "ALREADY EXISTS";
            return attendanceDAO.createRecord(bean);

        } catch (InvalidInputException e) {
            return "INVALID INPUT";
        } catch (Exception e) {
            e.printStackTrace();
            return "FAIL";
        }
    }
    public AttendanceBean viewRecord(String personName, Date attendanceDate) {
        return attendanceDAO.fetchRecord(personName, attendanceDate);
    }
    public List<AttendanceBean> viewAllRecords() {
        return attendanceDAO.fetchAllRecords();
    }
}
