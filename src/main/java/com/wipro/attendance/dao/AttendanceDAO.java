package com.wipro.attendance.dao;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import com.wipro.attendance.bean.AttendanceBean;
import com.wipro.attendance.util.DBUtil;
public class AttendanceDAO {
    public String createRecord(AttendanceBean bean) {
        String recordId = generateRecordID(bean.getPersonName(), bean.getAttendanceDate());
        if (recordId == null) return "FAIL";
        String sql = "INSERT INTO ATTENDANCE_TB (RECORDID, PERSONNAME, ATTENDANCE_DATE, STATUS, REMARKS) "
                   + "VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, recordId);
            ps.setString(2, bean.getPersonName());
            ps.setDate(3, new java.sql.Date(bean.getAttendanceDate().getTime()));
            ps.setString(4, bean.getStatus());
            ps.setString(5, bean.getRemarks());
            int rows = ps.executeUpdate();
            return (rows == 1) ? recordId : "FAIL";
        } catch (Exception e) {
            e.printStackTrace();
            return "FAIL";
        }
    }
    public AttendanceBean fetchRecord(String personName, java.util.Date attendanceDate) {
        String sql = "SELECT RECORDID, PERSONNAME, ATTENDANCE_DATE, STATUS, REMARKS "
                   + "FROM ATTENDANCE_TB WHERE PERSONNAME=? AND ATTENDANCE_DATE=?";
        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, personName);
            ps.setDate(2, new java.sql.Date(attendanceDate.getTime()));
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    AttendanceBean bean = new AttendanceBean();
                    bean.setRecordId(rs.getString("RECORDID"));
                    bean.setPersonName(rs.getString("PERSONNAME"));
                    bean.setAttendanceDate(rs.getDate("ATTENDANCE_DATE"));
                    bean.setStatus(rs.getString("STATUS"));
                    bean.setRemarks(rs.getString("REMARKS"));
                    return bean;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean recordExists(String personName, java.util.Date attendanceDate) {
        return fetchRecord(personName, attendanceDate) != null;
    }
    public List<AttendanceBean> fetchAllRecords() {
        List<AttendanceBean> list = new ArrayList<>();
        String sql = "SELECT RECORDID, PERSONNAME, ATTENDANCE_DATE, STATUS, REMARKS FROM ATTENDANCE_TB";
        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                AttendanceBean bean = new AttendanceBean();
                bean.setRecordId(rs.getString("RECORDID"));
                bean.setPersonName(rs.getString("PERSONNAME"));
                bean.setAttendanceDate(rs.getDate("ATTENDANCE_DATE"));
                bean.setStatus(rs.getString("STATUS"));
                bean.setRemarks(rs.getString("REMARKS"));
                bean.setRemarks(rs.getString("REMARKS"));
                list.add(bean);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    public String generateRecordID(String personName, java.util.Date attendanceDate) {
        if (personName == null || personName.length() < 2 || attendanceDate == null) return null;
        String datePart = new SimpleDateFormat("yyyyMMdd").format(attendanceDate);
        String namePart = personName.substring(0, 2).toUpperCase();
        String seqSql = "SELECT ATTENDANCE_SEQ.NEXTVAL FROM DUAL";
        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(seqSql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                int seq = rs.getInt(1);
                return datePart + namePart + seq;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
