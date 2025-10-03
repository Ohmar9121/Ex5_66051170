<%-- 
    Document   : success
    Created on : Sep 27, 2025, 7:09:22 PM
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
        <h2>${msg}</h2>
        <h2 style="color:green;">Student added successfully!</h2>
        <jsp:include page="allStudents.jsp" />


    </body>
</html>
