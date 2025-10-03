<%-- 
    Document   : index
    Created on : Sep 27, 2025, 3:46:56 PM
    Author     : hp
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <form action="StudentServlet" method="post">
            ID: <input type="number" name="studentId" required><br>
            Name: <input type="text" name="studentName" required><br>
            GPA: <input type="number" step="0.01" name="gpa" required><br>
            <input type="submit" value="Add Student">
        </form>

    </body>
</html>

