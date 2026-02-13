<%@ page import="java.util.List" %>
<%@ page import="com.wipro.attendance.bean.AttendanceBean" %>
<!DOCTYPE html>
<html>
<head>
    <title>All Attendance Records</title>
</head>
<body>
<h2>All Attendance Records</h2>
<%
String message = (String) request.getAttribute("message");
List<AttendanceBean> list = (List<AttendanceBean>) request.getAttribute("attendanceList");
if (message != null) {
%>
    <p><%= message %></p>
<%
} else if (list != null && !list.isEmpty()) {
    for (AttendanceBean bean : list) {
%>
        Person Name: <%= bean.getPersonName() %> <br>
        Date: <%= bean.getAttendanceDate() %> <br>
        Status: <%= bean.getStatus() %> <br>
        Remarks: <%= bean.getRemarks() %> <br>
        <br><br>
<%
    }
} else {
%>
    <p>No records available!</p>
<%
}
%>
</body>
</html>
