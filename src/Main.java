import java.util.List;
import model.User;
import service.UserService;
import model.Task;
import service.TaskService;
import model.Priority;
import model.TaskStatus;

class Main
{
	public static void main(String [] args) {
		System.out.println("Welcome to the LifeOS") ;
		
		UserService service = new UserService(); 
		
		User user1= service.createUser(21,"Sonali","sonali@gmail.com");
		User user2 = service.createUser(25,"Pranali","pranali@gmail.com");
		
	User foundUser = service.findUserById(21);
	System.out.println("Found User: " + foundUser.getName());
	
	User updateTheUser = service.updateUser(25,"Radha","Radha1234");
	
	System.out.println("Updated Name: " + updateTheUser.getName());
    System.out.println("Updated Email: " + updateTheUser.getEmail());

	boolean deleteTheUser = service.deleteUser(25);
	
	System.out.println("Deleted: " + deleteTheUser);
	
	User deletedUser = service.findUserById(25);
    System.out.println("After Delete: " + deletedUser);
	

	TaskService taskService = new TaskService(); 
		
		Task task1= taskService.createTask(1,21,"update","update files",Priority.HIGH,TaskStatus.TODO);
	    Task task2 = taskService.createTask(2,21,"save","save updated files",Priority.MEDIUM,TaskStatus.IN_PROGRESS);
		
		Task foundTask  = taskService.findTaskById(1);
		System.out.println("Found task: "+foundTask.getTitle());

		System.out.println("Priority: " + foundTask.getPriority());
        System.out.println("Status: " + foundTask.getStatus());

		Task statusUpdatedTask = taskService.updateTaskStatus(1, TaskStatus.IN_PROGRESS);
		System.out.println("New Status: "+statusUpdatedTask.getStatus());
		
		Task updateTheTask = taskService.updateTask(2,"Recheck","Revisit all the saved files");
		
		System.out.println("Updated title: "+updateTheTask.getTitle());
		System.out.println("Updated description: "+updateTheTask.getDescription());
		
		boolean deleteTheTask = taskService.deleteTask(2);
	
	System.out.println("Deleted: " + deleteTheTask);
	
	Task deletedTask = taskService.findTaskById(2);
    System.out.println("After Delete: " + deletedTask);
	
    List<Task> sonaliTasks = taskService.findTasksByUserId(21);

System.out.println("Tasks of Sonali:");

for(Task task : sonaliTasks)
{
    System.out.println(
        task.getTaskId() + " - " + task.getTitle()
    );
}



}
}
	
	