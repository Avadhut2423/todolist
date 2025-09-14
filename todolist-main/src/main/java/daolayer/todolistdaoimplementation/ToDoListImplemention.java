package daolayer.todolistdaoimplementation;
import configuration.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import configuration.SQLConnectionConfig;
import daolayer.ToDoListDao;
import pojolayer.ToDoListPojo;

public class ToDoListImplemention implements ToDoListDao{
	
	 public Connection con;
	 public Statement stm;
	 SQLConnectionConfig sqlConnectionConfig=SQLConnectionConfig.getSqlConnectionConfig();

	 public ToDoListImplemention() {
		 try {
			 con=sqlConnectionConfig.getConnection();
				 stm= con.createStatement();
			} catch (SQLException e) {
				e.printStackTrace();	
			}
			
	}
	//static int id=1;
	public String save(ToDoListPojo toDoListPojo) {

		String description=toDoListPojo.getDescription();
		String time=toDoListPojo.getTime();
		String status=toDoListPojo.getStatus();
		try {
		
		
		String query="INSERT INTO info(description,time,status) VALUES("+"'"+description+"'"+","+"'"+time+"'"+","+"'"+status+"'" +")";
		stm.executeUpdate(query);
		//id++;
		}
		catch(SQLException e) {
			e.getMessage();
		}
		return "Done";
	}

	
	public List<ToDoListPojo> getAllToDoList() throws SQLException {
		ResultSet result=stm.executeQuery("SELECT * FROM info");
		List<ToDoListPojo> list=new ArrayList();
		 String description;
		 String time;
		 String status;
		while (result.next()) {
			description =(String)result.getObject("description");
			time =(String)result.getObject("time");
			status =(String)result.getObject("status");
			ToDoListPojo doListPojo=new ToDoListPojo(description,time,status);
			list.add(doListPojo);
		}

		return list;
	}
	@Override
	public String update() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String delete(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

}
