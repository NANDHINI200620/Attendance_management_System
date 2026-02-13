<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.wipro.attendance.bean.AttendanceBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Attendance Details</title>
</head>
<body>
<h2>Attendance Details</h2>
<%
String message = (String) request.getAttribute("message");
AttendanceBean bean = (AttendanceBean) request.getAttribute("attendance");
if (message != null) {
%>
    <p><%= message %></p>
<%
} else if (bean != null) {
%>
    Person Name: <%= bean.getPersonName() %> <br><br>
    Attendance Date: <%= bean.getAttendanceDate() %> <br><br>
    Status: <%= bean.getStatus() %> <br><br>
    Remarks: <%= bean.getRemarks() %>
<%
} else {
%>
    <p>No matching records exists! Please try again!</p>
<%
}
%>
</body>
</html>
