

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/LoginServlet")
public class RegisterController extends HttpServlet {

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Connection con = null;
		PreparedStatement pStatement =null;
		
		System.out.println(req.getParameter("id"));
		System.out.println(req.getParameter("username"));
		System.out.println(req.getParameter("email"));
		System.out.println(req.getParameter("password"));
		
		int id = Integer.parseInt(req.getParameter("id"));
		String username= req.getParameter("username");
		String email =  req.getParameter("email");
		String password=  req.getParameter("password");
		
		DbModel dbModel = new DbModel();
		
		PrintWriter writer = resp.getWriter();
		
		try {
			con = DbModel.getConnection();
			String query = "SELECT id FROM users WHERE id = ?";
			pStatement = con.prepareStatement(query);
			
			pStatement.setInt(1, id);
			ResultSet rs = pStatement.executeQuery(query);
		
			if(rs.next()) {
				writer.write("ID Present, Logged in !");
			
			}
			else {
				query = "INSERT INTO users(id,name,email,pass) VALUES(id,username,email,password)";
				int rows = pStatement.executeUpdate(query);
				
				if(rows !=0) 
					writer.write("Login Succes, New User Created");
				else 
					writer.write("Login Failed");
		
				
			}
			
			
		} catch (SQLException e) {e.printStackTrace();}
		
		dbModel.closeRes(pStatement, con);
		
		
	
	}
	
}
