<%-- 
    Document   : error
    Created on : Sep 27, 2025, 7:07:50 PM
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
        <h2 style="color:red;">Error: ${errorMessage}</h2>
        <hr>
        <h3>All Students</h3>
        <jsp:include page="allStudents.jsp" />
    </body>
</html>
