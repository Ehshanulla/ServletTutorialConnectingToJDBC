package com;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/Home")
public class Home extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();


        String email = (String) req.getAttribute("userEmail");

        out.println("<html>");
        out.println("<head><title>Home Page</title></head>");
        out.println("<body style='font-family:Arial;text-align:center;margin-top:50px;'>");
        out.println("<h2>Welcome to the Home Page!</h2>");

        if (email != null) {
            out.println("<h3>Hello, " + email.substring(0,email.indexOf('@')) + "!</h3>");
        } else {
            out.println("<h3>Email not found in request!</h3>");
        }

        out.println("<form action='index.html' method='get'>");
        out.println("<input type='submit' value='Logout'/>");
        out.println("</form>");
        out.println("</body></html>");
    }
}

