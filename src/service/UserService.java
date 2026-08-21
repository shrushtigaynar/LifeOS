package service;
import model.User;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator ;
public class UserService 
{      
	private List<User> userList = new ArrayList<>();
	public User createUser(int id, String name , String email){
		User user = new User(id,name, email);
		userList.add(user);
		return user;
	}
	
	public User findUserById (int id){
		
		for(User user : userList){
			if (user.getId() == id)
			{
				return user;
			}
		}
			return null ;
	}
	
	public User updateUser(int id, String name , String email) {
		
		for (User user : userList)
		{
			if(user.getId() == id){
		      user.setName(name);
			  user.setEmail(email);
			return user;
			}
		}
		
		
		return null;
	}
	
	public boolean deleteUser(int id) {
		Iterator<User> iterator = userList.iterator() ;
		while(iterator.hasNext()) {
			User user = iterator.next() ;
			if (user.getId() == id)
			{
				iterator.remove();
				return true ;
			}
		}
		return false ;
}
}
