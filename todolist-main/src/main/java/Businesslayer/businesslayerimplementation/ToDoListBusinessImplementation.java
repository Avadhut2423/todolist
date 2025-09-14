package Businesslayer.businesslayerimplementation;

import Businesslayer.ToDoListBusiness;
import daolayer.todolistdaoimplementation.ToDoListImplemention;
import pojolayer.ToDoListPojo;

public class ToDoListBusinessImplementation implements ToDoListBusiness{
 ToDoListImplemention toDoListImplemention=new ToDoListImplemention();
 
	@Override
	public String createList(ToDoListPojo toDoListPojo) {
	
		String msg=toDoListImplemention.save(toDoListPojo);
		System.out.println(msg);
		return "ToDoList create sucessfully";
		
	}

}
