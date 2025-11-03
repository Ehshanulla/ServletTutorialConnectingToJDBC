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
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

@WebServlet("/signup")
public class SignupServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter pw = resp.getWriter();
        RequestDispatcher rdIndex = req.getRequestDispatcher("index.html");
        RequestDispatcher rdLogin = req.getRequestDispatcher("signin.html");

        String emailId = req.getParameter("emailId");
        String password = req.getParameter("password");

        try (Connection connection = DBConnection.getConnection();) {
            PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO login(emailId,password) VALUES (?, ?)");
            System.out.println("Connection successful, preparing insert...");

            ps.setString(1, emailId);
            ps.setString(2, password);

            int result = ps.executeUpdate();
            System.out.println("Insert executed: " + result);

            if (result > 0) {
                pw.println("<h3 style='color:green'>Signup successful! Please login below:</h3>");
                rdLogin.include(req, resp);
            } else {
                pw.println("<h3 style='color:red'>Signup failed. Try again!</h3>");
                rdIndex.include(req, resp);
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            pw.println("<h3>Email already exists! <a href='signup.html'>Try again</a></h3>");
        } catch (SQLException e) {
            e.printStackTrace(pw);
        }

        System.out.println("SignupServlet finished execution");
    }
}
