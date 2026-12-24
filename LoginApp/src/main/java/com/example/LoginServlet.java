package com.example;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        // read the login details sent from the form
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String saved;
        try {
            // get the saved password data for this username
            saved = new UserDao().findPassword(username);
        } catch (java.sql.SQLException e) {
            throw new ServletException(e);
        }

        if (saved == null) {
            req.setAttribute("error", "User not found. Please register.");
        } else if (!PasswordUtil.matches(password, saved)) {
            req.setAttribute("error", "Incorrect password");
        } else {
            // change the session id after login and keep the username in the session
            req.getSession();
            req.changeSessionId();
            req.getSession().setAttribute("user", username);
            // run a small post-quantum signature demo for the welcome page
            req.getSession().setAttribute("proof", QuantumSigner.signAndVerify(username));
            res.sendRedirect("welcome.jsp");
            return;
        }
        req.getRequestDispatcher("login.jsp").forward(req, res);
    }
}
