<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Attendance</title>
</head>
<body>

<h2>Add Attendance Record</h2>

<form action="MainServlet" method="post">

    <input type="hidden" name="operation" value="newRecord">

    Person Name:
    <input type="text" name="personName" required>
    <br><br>

    Attendance Date:
    <input type="date" name="attendanceDate" required>
    <br><br>

    Status:
    <select name="status">
        <option value="Present">Present</option>
        <option value="Absent">Absent</option>
    </select>
    <br><br>

    Remarks:
    <input type="text" name="remarks">
    <br><br>

    <input type="submit" value="Add Record">
</form>

</body>
</html>
