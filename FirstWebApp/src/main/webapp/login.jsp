<html>
<head>
<title>Login</title>
<script>
function validate() {
    if(document.f.username.value == "" || document.f.password.value == "") {
        alert("All fields are required");
        return false;
    }
    return true;
}
</script>
</head>
<body>

<h2>Login</h2>

<form name="f" action="LoginServlet" method="post" onsubmit="return validate()">
    Username: <input type="text" name="username"><br><br>
    Password: <input type="password" name="password"><br><br>
    <input type="submit" value="Login">
</form>

<p style="color:red">${error}</p>

<a href="register.jsp">New user? Register</a>

</body>
</html>
