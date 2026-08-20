import model.User;
import service.UserService;
class Main
{
	public static void main(String [] args) {
		System.out.println("Welcome to the LifeOS") ;
		
		UserService service = new UserService(); 
		
		User user = service.createUser(21,"Sonali","sonali@gmail.com");
		
	User foundUser = service.findUserById(21);

System.out.println("Found ID: " + foundUser.getId());
System.out.println("Found Name: " + foundUser.getName());
System.out.println("Found Email: " + foundUser.getEmail());
	}
}