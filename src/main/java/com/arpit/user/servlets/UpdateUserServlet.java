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
import java.sql.SQLException;

@WebServlet("/updateServlet")
public class UpdateUserServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private Connection connection;

    @Override
    public void init() throws ServletException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Load driver
            connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/mydb", "root", "arpit");
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException(e);
        }
        System.out.println("Servlet initialized");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String oldEmail = request.getParameter("oldEmail"); // email to identify user
        String newEmail = request.getParameter("email");    // new email
        String newPassword = request.getParameter("password"); // new password

        PreparedStatement pstmt = null;

        try {
            // Update email and password for the user
            String sql = "UPDATE user SET email = ?, password = ? WHERE email = ?";
            pstmt = connection.prepareStatement(sql);

            pstmt.setString(1, newEmail);
            pstmt.setString(2, newPassword);
            pstmt.setString(3, oldEmail);

            int rows = pstmt.executeUpdate();

            response.setContentType("text/html");
            if (rows > 0) {
                response.getWriter().println("<h2>User updated successfully!</h2>");
            } else {
                response.getWriter().println("<h2>No user found with that email.</h2>");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("<h2>Error: " + e.getMessage() + "</h2>");
        } finally {
            try {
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
