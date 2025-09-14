package pojolayer;


public class ToDoListPojo {
	private String description;
	private String time;
	private String status;
	private Integer id;
		
	public ToDoListPojo() {
		
	}

	public ToDoListPojo(String description, String time, String status) {
		this.description = description;
		this.time = time;
		this.status = status;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	public void setId(Integer id) {
		this.id=id;
	}
	public Integer getId() {
		return id;
	}

	@Override
	public String toString() {
		return "ToDoListPojo [description=" + description + ", time=" + time + ", status=" + status + ", id=" + id
				+ "]";
	}



}
