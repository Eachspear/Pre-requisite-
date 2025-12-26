<%
    if(session.getAttribute("user") == null) {
        response.sendRedirect("login.jsp");
    }
%>

<h2>Welcome ${user}</h2>

<form action="LogoutServlet" method="post">
    <input type="submit" value="Logout">
</form>
