package daolayer;

import pojolayer.ToDoListPojo;

public interface ToDoListDao {
	//create
	public String save(ToDoListPojo toDoListPojo);
	//update
	public String update();
	//delete
	public String delete( Integer id);
	
}
