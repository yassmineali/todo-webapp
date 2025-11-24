<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Home</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>


<div class="card">

    <%
        String msg = (String) request.getAttribute("msg");
        if (msg != null) {
    %>
    <div class="success"><%= msg %></div>
    <% } %>

    <h2>Welcome</h2>

    <a class="btn" href="login.jsp">Connect</a>
    <br>
    <a class="btn" href="detail">Info Session</a>

</div>

</body>
</html>
