<%
  // prevent browsers from keeping this private page cached
  response.setHeader("Cache-Control", "no-store");
  // send users to login if they do not have a session
  if (session.getAttribute("user") == null) {
    response.sendRedirect("login.jsp");
    return;
  }
%>
<h2>Welcome, ${sessionScope.user}!</h2>
<form action="logout" method="post">
  <button type="submit">Logout</button>
</form>
<p>${sessionScope.proof}</p>
