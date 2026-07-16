package com.example;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.sql.*;

@WebServlet(name = "LoginController", value = "/login")
public class LoginController extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        DBModel model = new DBModel();
        ResultSet rs = model.checkOnlyId(id);

        System.out.println("Entered ID: " + id);


        HttpSession session = req.getSession();

        try {

            if (rs.next()) {

                // User already exists
                session.setAttribute("id", rs.getInt("id"));
                session.setAttribute("username", rs.getString("name"));
                session.setAttribute("email", rs.getString("email"));

                req.getRequestDispatcher("/Login.jsp").forward(req, res);

            } else {

                int result = model.updateTable(id, username, email, password);

                if (result > 0) {

                    session.setAttribute("id", id);
                    session.setAttribute("username", username);
                    session.setAttribute("email", email);

                    req.getRequestDispatcher("/Register.jsp").forward(req, res);

                } else {

                    req.getRequestDispatcher("/Failed.jsp").forward(req, res);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}