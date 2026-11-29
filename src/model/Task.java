package model;
import exception.InvalidUserException;
public class Task implements java.io.Serializable
{
	private int taskId;
	private int userId;
	private String title;
	private String description;
	private Priority priority;
	private TaskStatus status;

	
	public int getTaskId(){
		return taskId;
	}
	
	public int getUserId(){
		return userId;
	}

	public String getTitle(){
		return title ;
	}
	
	public String getDescription(){
		return description;
	}

	public Priority getPriority() {
		return priority ;
	}

	public TaskStatus getStatus() {
		return status;
	}


	public void setTaskId (int taskId){
		if(taskId <= 0){
			throw new InvalidUserException("Invalid Id");
		}
		this.taskId = taskId ;
	}

	public void setUserId(int userId){
		if(userId <= 0){
			throw new InvalidUserException("Invalid user Id");
		}
		this.userId = userId;
	}
	
	public void setTitle(String title){
		if (title == null || title.isBlank())
		{
			throw new InvalidUserException("Invalide title");
		}
		this.title = title;
	}
	
	public void setDescription(String description) {
		if (description == null || description.isBlank())
		{
			throw new InvalidUserException("Invalid description");
		}
		this.description = description ;
	}

	public void setPriority(Priority priority){
		if(priority == null){
			throw new InvalidUserException("Invalid priority");
		}
		this.priority = priority;
	}

	public void setStatus(TaskStatus status){
		if(status == null){
			throw new InvalidUserException("Invalid status");
		}
		this.status = status;
	}
	
	public Task(int taskId, int userId, String title, String description, Priority priority, TaskStatus status){
		if(taskId <= 0){
			throw new InvalidUserException("Invalid Id");
		}
			this.taskId = taskId ;

		if(userId <= 0){
			throw new InvalidUserException("Invalid userId");
		}
		this.userId = userId;
			
		if(title == null || title.isBlank()) {
			throw new InvalidUserException("Invalid title");
		}
		this.title = title ;
		
		if (description == null || description.isBlank())
		{
			throw new InvalidUserException("Invalid description");
		}
		this.description = description ;

		if(priority == null){
			throw new InvalidUserException("Invalid priority");
		}
		this.priority = priority;

		if(status == null){
			throw new InvalidUserException("Invalid status");
		}
		this.status = status;
	}
}