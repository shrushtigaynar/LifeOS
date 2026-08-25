import model.User;
import service.UserService;
import model.Task;
import service.TaskService;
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
		
		Task task1= taskService.createTask(1,21,"update","update files");
	    Task task2 = taskService.createTask(2,"save","save updated files");
		
		Task foundTask  = taskService.findTaskById(1);
		System.out.println("Found task: "+foundTask.getTitle());
		
		Task updateTheTask = taskService.updateTask(2,"Recheck","Revisit all the saved files");
		
		System.out.println("Updated title: "+updateTheTask.getTitle());
		System.out.println("Updated description: "+updateTheTask.getDescription());
		
		boolean deleteTheTask = taskService.deleteTask(2);
	
	System.out.println("Deleted: " + deleteTheTask);
	
	Task deletedTask = taskService.findTaskById(2);
    System.out.println("After Delete: " + deletedTask);
	}
}
	
	