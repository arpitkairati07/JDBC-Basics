package com.arpit.user.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/readServlet")
public class ReadUserServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private Connection connection;

    @Override
    public void init() throws ServletException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/mydb", "root", "arpit");
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException(e);
        }
        System.out.println("Servlet initialized");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email"); // email to identify user
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            String sql = "SELECT firstName, lastName, email FROM user WHERE email = ?";
            pstmt = connection.prepareStatement(sql);
            pstmt.setString(1, email);

            rs = pstmt.executeQuery();

            response.setContentType("text/html");
            if (rs.next()) {
                response.getWriter().println("<h2>User Details:</h2>");
                response.getWriter().println("First Name: " + rs.getString("firstName") + "<br>");
                response.getWriter().println("Last Name: " + rs.getString("lastName") + "<br>");
                response.getWriter().println("Email: " + rs.getString("email") + "<br>");
            } else {
                response.getWriter().println("<h2>No user found with that email.</h2>");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("<h2>Error: " + e.getMessage() + "</h2>");
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void destroy() {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("Servlet destroyed");
    }
}
