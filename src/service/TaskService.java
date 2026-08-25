package service;
import model.Task;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator ;
public class TaskService
{      
	private List<Task> taskList = new ArrayList<>();

	public Task createTask(int taskId, int userId, String title , String description){
		Task task = new Task(taskId,userId, title, description);
		taskList.add(task);
		return task;
	}
	
	public Task findTaskById (int taskId){
		
		for(Task task : taskList){
			if (task.getTaskId() == taskId)
			{
				return task;
			}
		}
			return null ;
	}
	
	public Task updateTask(int taskId, String title , String description) {
		
		for (Task task : taskList)
		{
			if(task.getTaskId() == taskId){
		      task.setTitle(title);
			  task.setDescription(description);
			return task;
			}
		}
		
		
		return null;
	}
	
	public boolean deleteTask(int taskId) {
		Iterator<Task> iterator = taskList.iterator() ;
		while(iterator.hasNext()) {
			Task task = iterator.next() ;
			if (task.getTaskId() == taskId)
			{
				iterator.remove();
				return true ;
			}
		}
		return false ;
}
}
