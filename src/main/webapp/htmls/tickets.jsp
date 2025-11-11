<%@ page import="java.util.List" %>
<%@ page import="ir.maktabsharif.model.Ticket" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    List<Ticket> tickets = (List<Ticket>) request.getAttribute("tickets");
    String departure = request.getAttribute("departure").toString();
    String destination = request.getAttribute("destination").toString();
    String route = departure+"->"+destination;
%>
<html>
<head>
    <title>Tickets</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/tickets.css">
</head>
<body>
<div class="header-container">
    <h1>Tickets</h1>
    <h2><%=route%>
    </h2>
</div>
<hr>
<table>
    <thead>
    <tr>
        <th>Route</th>
        <th id="company">Company Name</th>
        <th id="take">TakeOff Time</th>
        <th id="land">Landing Time</th>
        <th id="price">Price</th>
        <th id="stock">Stock</th>
    </tr>
    </thead>
    <tbody id="tbody">
    <%for (Ticket ticket:tickets){%>
        <tr>
            <td><%=route%></td>
            <td><%=ticket.getCompanyName()%></td>
            <td><%=ticket.getDepartureTime().toString().replace("T"," ")%></td>
            <td><%=ticket.getDestinationTime().toString().replace("T"," ")%></td>
            <td><%=ticket.getPrice()%></td>
            <td><%=ticket.getQuantity()%></td>
        </tr>
    <%}%>
    </tbody>
</table>
<input type="hidden" value="<%=departure%>" id="departure">
<input type="hidden" value="<%=destination%>" id="destination">
</body>
<script src="<%=request.getContextPath()%>/scripts/tickets.js">
</script>
</html>
