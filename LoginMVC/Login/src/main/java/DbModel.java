import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class DbModel {

	  public static String url = "jdbc:mysql://localhost:3306/servlet_practice";
	  public static String user = "root";
	  public static String password = "Adarsh2211";

    public static Connection getConnection() throws SQLException {

        try {
        	  Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL Driver not found", e);
        }
        return DriverManager.getConnection(url, user, password);
    }
    
    
    
    
    public static void closeRes(PreparedStatement ps, Connection con) {
    	try {
    		ps.close();
			con.close();
		} catch (SQLException e) {	e.printStackTrace();}
    	
		
	}
    
    
}