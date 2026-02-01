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

@WebServlet("/addServlet")
public class CreateUserServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
	private Connection connection;

    @Override
    public void init() throws ServletException {
    	try {
			connection = DriverManager.getConnection("jdbc:mysql://localhost/mydb","root","arpit");
		} catch (SQLException e) {
			e.printStackTrace();
		}
        System.out.println("Servlet initialized");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String firstName = request.getParameter("firstname");
        String lastName  = request.getParameter("lastname");
        String email     = request.getParameter("email");
        String password  = request.getParameter("password");

        Connection connection = null;
        PreparedStatement pstmt = null;

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to mydb
            connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/mydb", // <-- your database name
                "root",                              // <-- your DB username
                "arpit"                           // <-- your DB password
            );

            // Prepare SQL statement
            String sql = "INSERT INTO user(firstName, lastName, email, password) VALUES (?, ?, ?, ?)";
            pstmt = connection.prepareStatement(sql);
            pstmt.setString(1, firstName);
            pstmt.setString(2, lastName);
            pstmt.setString(3, email);
            pstmt.setString(4, password);

            // Execute
            int rows = pstmt.executeUpdate();

            // Send response
            response.setContentType("text/html");
            if (rows > 0) {
                response.getWriter().println("<h2>User added successfully!</h2>");
            } else {
                response.getWriter().println("<h2>Failed to add user.</h2>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h2>Error: " + e.getMessage() + "</h2>");
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (connection != null) connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }


    @Override
    public void destroy() {
        // runs when servlet is destroyed
    	try {
			connection.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
        System.out.println("Servlet destroyed");
    }
}
