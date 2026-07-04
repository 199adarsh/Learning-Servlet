package com.example;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import static java.lang.System.out;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/login")
public class HelloServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        int executedUpdate ;

        //Read Form
        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("Uname");
        String email = req.getParameter("email");
        String pass = req.getParameter("pass");

        PrintWriter out = res.getWriter();
        PreparedStatement prepStatement = null;


        try {

            //Load Class
            Class.forName("com.mysql.cj.jdbc.Driver");

            //Connect to MySQL
            String url = "jdbc:mysql://localhost:3306/servlet_practice";
            String user = "root";
            String password = "Adarsh2211";
            Connection connection = DriverManager.getConnection(url, user, password);

            //Check if ID exist
            String query = "SELECT id FROM users WHERE id = ?";
            prepStatement = connection.prepareStatement(query);

            prepStatement.setInt(1,id);
            ResultSet rs = prepStatement.executeQuery();



            if (rs.next()) {
                //If exist print ID exist
                out.println("<h1>ID already exists!</h1>");

            } else {

                //else add the data into db
                query = "INSERT INTO users(id,name,email,password) VALUES (?,?,?,?)";

                prepStatement = connection.prepareStatement(query);

                prepStatement.setInt(1, id);
                prepStatement.setString(2, name);
                prepStatement.setString(3, email);
                prepStatement.setString(4, pass);
                executedUpdate = prepStatement.executeUpdate();

                out = res.getWriter();


                if (executedUpdate != 0) {
                    //id data inserted print login success
                    out.println("<H1>Login Successful ! </H1>");
                } else {

                    //if query failed then show unsuccessful
                    out.println("<H1>Login Unsuccessful ! </H1>");

                }
            }

            //close resources
            prepStatement.close();
            out.close();
            connection.close();

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);

        }
    }
}
