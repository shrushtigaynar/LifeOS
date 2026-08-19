import model.User;
import service.UserService;
class Main
{
	public static void main(String [] args) {
		System.out.print("Welcome to the LifeOS") ;
		
		UserService service = new UserService(); 
		User user = service.createUser(20,"Sonali","sonali@gmail.com");
		System.out.println("Id: "+user.getId());
		System.out.println("Name : "+user.getName());
		System.out.println("Email : "+user.getEmail());
	}
}