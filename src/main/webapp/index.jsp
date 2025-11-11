<%@ page import="ir.maktabsharif.model.User" %>
<%@ page import="ir.maktabsharif.enums.Role" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Welcome</title>
    <link rel="stylesheet" href="css/LandingPage.css">
</head>
<body style="background-image: url('<%=request.getContextPath()%>/bg.jpg')">

<h1>Welcome to Reservation Airplane Tickets</h1>
<%if (session.getAttribute("user") == null){%>
<a href="register"><button>Register</button></a>
<a href="login"><button>Login</button></a>
<%}else{%>
<%User user = (User) session.getAttribute("user");
    if(user.getRole() == Role.ADMIN){%>
<a href="admin-panel"><button>Admin Panel</button></a>
<%}%>
<a href="tickets"><button>Buy Ticket</button></a>
<a href="my-tickets"><button>My Tickets</button></a>
<a href="logout"><button>LogOut</button></a>
<%}%>

</body>
</html>