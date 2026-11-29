package model;
import exception.InvalidUserException;
public class User implements java.io.Serializable
{
	 private int id ;
	 private String name ;
	private String email ;
	
	public int getId() {
		return id;
	}
	
	public String getName() {
		return name ;
	}
	
	public String getEmail () {
		return email;
	}
	   public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new InvalidUserException("Invalid name");
        }
        this.name = name;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new InvalidUserException("Invalid email");
        }
        this.email = email;
    }
	
	public User (int id,String name , String email){
		if (id <= 0) {
			throw new InvalidUserException("User ID must be greater than 0");
			// obj is not created here
		}
		 this.id = id;
		
		if(name == null || name.isBlank()) {
			throw new InvalidUserException("Invalid name");
		}
	         this.name = name ; 
		
		if(email == null || email.isBlank()){
			throw new InvalidUserException("Invalid email");
		}
		    this.email = email;
		
	}
}
