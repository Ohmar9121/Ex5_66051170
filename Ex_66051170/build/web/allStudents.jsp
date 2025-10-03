<%-- 
    Document   : Student
    Created on : Sep 27, 2025, 6:22:00 PM
    Author     : hp
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Student List</title>
</head>
<body>
<table border="1">
    <tr><th>ID</th><th>Name</th><th>GPA</th></tr>
    <c:forEach var="s" items="${students}">
        <tr>
            <td>${s.studentId}</td>
            <td>${s.studentName}</td>
            <td>${s.gpa}</td>
        </tr>
    </c:forEach>
</table>
<a href="index.jsp">Back to Add Student</a>

</body>
</html>

