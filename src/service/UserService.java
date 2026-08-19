package service;
import model.User;
public class UserService 
{
	public User createUser(int id, String name , String email){
		User user = new User(id,name, email);
		return user;
	}
}
