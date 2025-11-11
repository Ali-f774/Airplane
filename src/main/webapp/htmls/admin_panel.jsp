<%@ page import="java.io.BufferedReader" %>
<%@ page import="java.io.FileReader" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    List<String> cities;
    try(BufferedReader reader = new BufferedReader(new FileReader(request.getServletContext().getRealPath("/cities.txt")))) {
    cities = reader.readAllLines();
}%>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>AdminPanel</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/Register.css">
</head>
<body style="background-image: url(<%=request.getContextPath()%>/bg.jpg)">
<div>
    <h1>ADD Ticket</h1><br>
</div>
<div>
    <form id="form">
        <label for="companyName">CompanyName</label><br>
        <input id="companyName" name="companyName" type="text" required>
        <br>
        <label for="departure">Departure City</label><br>
        <select name="departure" id="departure" required>
            <%for (String city : cities) {%>
            <option value="<%=city%>"><%=city%></option>
            <%}%>
        </select>
        <br>
        <label for="destination">Destination City</label><br>
        <select name="destination" id="destination" required>
            <%for (String city : cities) {%>
            <option value="<%=city%>"><%=city%></option>
            <%}%>
        </select>
        <br>
        <label for="departureTime">Departure Time</label>
        <input id="departureTime" name="departureTime" type="datetime-local" required>
        <br>
        <label for="destinationTime">Destination Time</label>
        <input id="destinationTime" name="destinationTime" type="datetime-local" required>
        <br>
        <label for="price">Price</label>
        <input id="price" name="price" type="number" required>
        <br>
        <label for="quantity">Quantity</label>
        <input id="quantity" name="quantity" type="number" min="10" max="100" step="1" required>
        <br>
        <div style="display: flex;justify-content: space-between;width: 60%;margin-left: 20%">
            <input style="margin-left: 0" id="submit" type="submit" value="Add Ticket"><div id="alert" style="width: 300px;height: 50px;"></div>
        </div>
    </form>
</div>
</body>
<script src="<%=request.getContextPath()%>/scripts/admin_panel.js"></script>
</html>
