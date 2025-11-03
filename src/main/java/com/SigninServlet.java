package com;

import com.resource.DBConnection;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/signin")
public class SigninServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter pw = resp.getWriter();
        String emailId = req.getParameter("emailId");
        String password = req.getParameter("password");
        RequestDispatcher rd1 = req.getRequestDispatcher("index.html");
        RequestDispatcher rd2 = req.getRequestDispatcher("Home");

        try (Connection conn = DBConnection.getConnection();) {

            PreparedStatement ps = conn.prepareStatement(
                    "SELECT * FROM login WHERE emailId=? AND password=?");
            ps.setString(1, emailId);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // Valid
                req.setAttribute("userEmail",emailId);
                rd2.forward(req, resp);
            } else {
                // Invalid login
                pw.println("<html><body><h3>Invalid credentials! Try again.</h3></body></html>");
                rd1.include(req, resp);
            }

        } catch (SQLException e) {
            e.printStackTrace(pw);
        }
    }
}

