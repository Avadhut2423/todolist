package configuration;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SQLConnectionConfig {
	static SQLConnectionConfig myobj=null;	
	private  Connection connection;
	String url = "jdbc:mysql://localhost:3306/todolist";
	String user = "root";
	String password = "Admin@123";
	
	private SQLConnectionConfig() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		}
		
		try {
			connection= DriverManager.getConnection(url,user,password);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	
	public static SQLConnectionConfig getSqlConnectionConfig() {

		if (myobj==null) {
			myobj=new SQLConnectionConfig();
		}
		
		return myobj;

	}
	
	public  Connection getConnection() {
		return connection;
		
	}
}
