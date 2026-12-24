<%-- show the login form and any error from the server --%>
<h2>Login</h2>
<p style="color:red">${error}</p>
<form action="login" method="post" onsubmit="return validateForm(this)">
  Username: <input type="text" name="username" required><br>
  Password: <input type="password" name="password" required><br>
  <button type="submit">Login</button>
</form>
<a href="register.jsp">New user? Register</a>
<script src="validate.js"></script>
