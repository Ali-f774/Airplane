<%@ page import="java.io.FileReader" %>
<%@ page import="java.io.BufferedReader" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    List<String> cities;
    try(BufferedReader reader = new BufferedReader(new FileReader(request.getServletContext().getRealPath("/cities.txt")))) {
        cities = reader.readAllLines();
    }%>
<html>
<head>
    <title>Chose Route</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/Register.css">
</head>
<body style="background-image: url(<%=request.getContextPath()%>/bg.jpg)">
<form action="<%=request.getContextPath()%>/tickets" id="form">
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
    <div style="display: flex;justify-content: space-between;width: 60%;margin-left: 20%">
        <input style="margin-left: 0" id="submit" type="submit" value="Search"><div id="alert" style="width: 300px;height: 50px;"></div>
    </div>
</form>
</body>
<script>
    const form = document.getElementById("form")
    const departure = document.getElementById("departure")
    const destination = document.getElementById("destination")
    const alert = document.getElementById("alert")
    form.addEventListener("submit",checkInputs)
    function checkInputs(event){
        if (departure.value === destination.value){
            event.preventDefault()
            alert.innerHTML = "<h3 style='color:red'>Departure And Destination Cities Are Equals!</h3>"
        }
    }
</script>
</html>
