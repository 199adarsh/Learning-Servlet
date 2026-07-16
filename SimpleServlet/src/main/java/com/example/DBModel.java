package com.example;

import java.sql.*;

public class DBModel {

    Connection getConnection() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            String url ="jdbc:mysql://localhost:3306/servlet_practice";
            String username= "root";
            String pass = "Adarsh2211";

            return DriverManager.getConnection(url,username,pass);

        } catch (Exception e) {throw new RuntimeException(e);}
    }

    public ResultSet checkOnlyId(int id) {

        try {

            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM users WHERE id=?;");
            ps.setInt(1, id);

            return ps.executeQuery();
        } catch (SQLException e) {throw new RuntimeException(e);}

    }

    public int updateTable(int id, String username, String email, String password) {

        try {

            Connection con = getConnection();

            PreparedStatement ps = con.prepareStatement("INSERT INTO users(id,name,email,password) VALUES(?,?,?,?)");

            ps.setInt(1, id);
            ps.setString(2, username);
            ps.setString(3, email);
            ps.setString(4, password);

            return ps.executeUpdate();

        } catch (SQLException e) {return 0;}
    }
}