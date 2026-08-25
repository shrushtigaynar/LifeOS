package model;
import exception.InvalidUserException;
public class Task
{
	private int taskId;
	private int userId;
	private String title;
	private String description;
	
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
	public void setTaskId (int taskId){
		if(taskId <= 0){
			throw new InvalidUserException("Invalid Id");
		}
		this.taskId = taskId ;
	}

	public void setUserId(int UserId){
		if(userId <= 0){
			throw new InvalidUserEXception("Invalid user Id");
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
	
	public Task(int taskId, int userId, String title, String description){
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
	}
}