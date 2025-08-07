import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;



public class Main {
	
	static ArrayList<Artist> Artistlist = new ArrayList<Artist>();
	static ArrayList<Listener> Listenerlist = new ArrayList<Listener>();
	static ArrayList<User> userlist = new ArrayList<User>();

	static Scanner scanner = new Scanner(System.in);
	
	public static void ListenerMenu(Listener l) throws InterruptedException {
		System.out.println("welcome " + l.getName());
		int in = -1;
		
		while(in != 5) {
			System.out.println("1.Create Playlist");
			System.out.println("2.Remove Playlist");
			System.out.println("3.Edit Playlist");
			System.out.println("4.Play");
			System.out.println("5.Exit");
			
			in = scanner.nextInt();


			switch(in) {
			case 1:
				l.CreatePlaylist();
				break;
			case 2:
				l.removePlaylist();
				break;
			case 3:
				l.EditPlaylist(Artistlist);
				break;
			case 4:
				l.playsong();
				break;
			default:
				break;
			
			}
			
		}

		

	}
	
	public static void ArtistMenu(Artist a) {

		int in = -1;
		
		while(in != 7) {
			System.out.println("welcome ");
			System.out.println("1.Set Artistic Name");
			System.out.println("2.Create Song");
			System.out.println("3.Create Album");
			System.out.println("4.Remove Album");
			System.out.println("5.Remove Song");
			System.out.println("6.Edit Album");
			System.out.println("7.Exit");
			
			in = scanner.nextInt();


			switch(in) {
			case 1:
				System.out.println("Name:");
				a.setArtisticName(scanner.next());
				break;
			case 2:
				a.CreateSong();
				break;
			case 3:
				a.CreateAlbum();
				break;
			case 4:
				a.removeAlbum();
				break;
			case 5:
				a.removeSong();
				break;
			case 6:
				a.Edit();
				break;
			default:
				break;
			
			}
			
		}

		

	}

//////////////////////Authentication////////////////////
	public static void SignUp() {
		

		boolean invalidUN = true;
		
		System.out.println("Username:");
		String username = scanner.next();

		System.out.println("Password:");
		String password = scanner.next();
		
		
		//check is user name is valid
		if(userlist.isEmpty()) 
			invalidUN = false;

		while(invalidUN) {
			invalidUN = false;
			for(User u: userlist) {
				if(u.getUsername().equals(username)) {
					invalidUN = true;
					System.out.println("username already exists");
					break;
				}
			}
			if(invalidUN) {
				System.out.println("Username:");
				username = scanner.next();

				System.out.println("Password:");
				password = scanner.next();
				
			}
		}

		
		System.out.println("Enter FirstName:");
		String firstname = scanner.next();
		
		System.out.println("Enter LastName:");
		String lastname = scanner.next();
		
		System.out.println("Enter Gender:");
		String gender = scanner.next();
		
		//date of birth
		System.out.println("Enter Date of Birth (Year Month Day)");
		LocalDate dateOfBirth = LocalDate.of(scanner.nextInt(),scanner.nextInt(),scanner.nextInt());
		

		System.out.println("Enter UserType:" + "\n" + "1.Listener " + "2.Artist");

		switch(scanner.nextInt()) {
		case 1: 
			scanner.nextLine();
			Listener l = new Listener(username, password,firstname,lastname, gender, dateOfBirth, 0);
			l.setName(firstname+" " +lastname);
			Listenerlist.add(l);
			userlist.add(l);
			break;
		case 2:
			scanner.nextLine();
			Artist a = new Artist(username, password,firstname,lastname, gender, dateOfBirth, 1);
			a.setArtisticName(firstname + " " + lastname);
			Artistlist.add(a);
			userlist.add(a);	
			break;

		default:
			break;
		}


		System.out.println("User " + username + " created.");

		
	}
	
	public static User SignIn() {
		
		scanner.nextLine();
	
		System.out.println("Enter Username:");
		String username = scanner.next();
		
		
		System.out.println("Enter Password:");
		String password = scanner.next();
		
		//check
		for(User u: userlist) {
			if(u.checkPassword(password) && u.checkUsername(username))
				return u;
				
		}
		
		System.out.println("user not found");
		return null;
	}

//////////////////////////////////////////////////////////

	public static void main(String[] args) {
		
		LocalDate birth = LocalDate.of(2015, 1, 19);
		Artist ar = new Artist("user","pass", "first","last", "gender",birth, 1);
		ar.setArtisticName("unknown");
		Artistlist.add(ar);
		
		Album al = new Album("album", ar.getArtisticName());
		ar.Albumlist.add(al);
		
		Song song2 = new Song("song2", ar.getArtisticName(), 20);
		ar.Songlist.add(song2);
		al.Add(song2);
		song2.setAlbumName(al.getName());
		
		Song song = new Song("song1", ar.getArtisticName(), 200);
		ar.Songlist.add(song);
		al.Add(song);
		song.setAlbumName(al.getName());

		
		int input = 0;
		while(input != 2 || input != 1 || input != 3) {
			System.out.println("1.SignUp\n"  + "2.SignIn\n" + "3.Exit\n");
			input = scanner.nextInt();
			switch(input) {
			case 1:
				SignUp();
				break;
			case 2:
				User u = SignIn();
				if(u != null) {
					switch(u.type) {
					case 0:
						try {
							ListenerMenu((Listener) u);
						} catch (InterruptedException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						break;
					case 1:
						ArtistMenu((Artist) u);
						break;
					default:
						break;
					
					}
				}
				break;
			case 3:
				System.exit(0);
				break;
			default:
				System.out.println("INVALID INPUT");
				break;
			}
			
		}
		
	}



}
