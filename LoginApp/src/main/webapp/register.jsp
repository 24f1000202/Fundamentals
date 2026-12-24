<%-- let a new user enter a username and password --%>
<h2>Register</h2>
<p style="color:red">${error}</p>
<form action="register" method="post" onsubmit="return validateForm(this)">
  Username: <input type="text" name="username" required><br>
  Password: <input type="password" name="password" required><br>
  <button type="submit">Register</button>
</form>
<a href="login.jsp">Back to login</a>
<script src="validate.js"></script>
