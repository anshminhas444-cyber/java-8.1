package com.example;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Fetch form data
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Simple authentication logic (can be replaced with DB check)
        if ("admin".equals(username) && "1234".equals(password)) {
            out.println("<h2>Welcome, " + username + "!</h2>");
            out.println("<p>Login Successful.</p>");
        } else {
            out.println("<h2>Invalid username or password.</h2>");
            out.println("<a href='index.html'>Try again</a>");
        }

        out.close();
    }
}
