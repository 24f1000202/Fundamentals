package com.example;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private final UserDao users = new UserDao();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String error = null;

        // check the basic username and password rules
        if (username == null || !username.matches("[A-Za-z0-9_]{3,20}")
                || password == null || password.length() < 6) {
            error = "Invalid username or password format";
        } else {
            try {
                // hash the password before saving it
                if (!users.addUser(username, PasswordUtil.hash(password))) error = "Username already taken";
            } catch (java.sql.SQLException e) {
                throw new ServletException(e);
            }
        }

        if (error != null) {
            req.setAttribute("error", error);
            req.getRequestDispatcher("register.jsp").forward(req, res);
            return;
        }
        res.sendRedirect("login.jsp");
    }
}
