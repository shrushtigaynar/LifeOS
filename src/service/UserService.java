package service;
import model.User;
import java.util.List;
import java.util.ArrayList;
public class UserService 
{      
	private List<User> Userlist = new ArrayList<>();
	public User createUser(int id, String name , String email){
		User user = new User(id,name, email);
		Userlist.add(user);
		return user;
	}
	
	public User findUserById (int id){
		
		for(User user : Userlist){
			if (user.getId() == id)
			{
				return user;
			}
		}
			return null ;
	}
		
}
