import java.time.LocalDate;
import java.util.ArrayList;

public class User {

	private String firstname;
	private String lastname;
	private String username;
	private String password;
	private String gender;
	private LocalDate dateofbirth;
	int type; // 0 for listener, 1 for artist
	
	static ArrayList<Artist> Artistlist = new ArrayList<Artist>();
	static ArrayList<Listener> Listenerlist = new ArrayList<Listener>();
	

	public User(String username, String password,String firstname, String lastname, String gender, LocalDate dateofbirth, int type) {
		super();
		this.username = username;
		this.password = password;
		this.firstname = firstname;
		this.lastname = lastname;
		this.gender = gender;
		this.dateofbirth = dateofbirth;
		this.type = type;
	}


	public String getUsername() {
		return username;
	}
	
	public String getPassword() {
		return username;
	}
	
	public boolean checkUsername(String username) {
		if(this.username.equals(username))
			return true;
		else
			return false;
	}
	
	public boolean checkPassword(String password) {
		if(this.password.equals(password))
			return true;
		else
			return false;
	}

	
}
