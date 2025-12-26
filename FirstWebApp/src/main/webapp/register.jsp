<html>
<head>
<title>Register</title>
<script>
function validate() {
    if(document.f.username.value == "" || document.f.password.value == "") {
        alert("All fields required");
        return false;
    }
    return true;
}
</script>
</head>
<body>

<h2>Register</h2>

<form name="f" action="RegisterServlet" method="post" onsubmit="return validate()">
    Username: <input type="text" name="username"><br><br>
    Password: <input type="password" name="password"><br><br>
    <input type="submit" value="Register">
</form>

</body>
</html>
