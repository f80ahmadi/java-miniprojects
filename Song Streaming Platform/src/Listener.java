import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class Listener extends User {
	
	String name;
	Song last = null;
	ArrayList<Playlist> playLists = new ArrayList<Playlist>();
	Scanner scan = new Scanner (System.in);
	
	public Listener(String username, String password, String firstname, String lastname, String gender, LocalDate dateofbirth, int type) {
		super(username, password,firstname,lastname, gender, dateofbirth, type);
		// TODO Auto-generated constructor stub
	}

	public void setName(String listenername) {
		name = listenername;
		
	}
	
	public String getName() {
		return name;
		
	}
	

	public Playlist Search(String name) {
		for(Playlist pl : playLists) {
			if(pl.getName().equalsIgnoreCase(name)) {
				return pl;
			}	
		}
		return null;	
	}
	
	
	//create playlist
	public void CreatePlaylist() {
		
		System.out.println("Playlist name:");
		String pname = scan.next();
		

		boolean exists = false;

		for(Playlist p : playLists) {
			if(p.getName().equals(pname)) {
				System.out.println("Playlist Already exists");
				exists = true;
				break;
			}
		}

		if(playLists.isEmpty() || !exists) {
			Playlist newp = new Playlist(pname,this.name);
			playLists.add(newp);
			System.out.println(pname + " successfuly created");

		}
		
	}
	
	//remove playlist
	public void removePlaylist() {
		

		boolean removed = false;
		
		if(!playLists.isEmpty()) {
			
			System.out.println("Enter playlist name:");
			String pname = scan.next();
			
			
			for(Playlist p: playLists) {
				System.out.println(p.getName());
			}
			
			for(Playlist p : playLists) {
				if(p.getName().equals(pname)) {
					playLists.remove(p);
					removed = true;
					System.out.println("Playlist removed");
					break;
				}
			}
			
			if(!removed)
				System.out.println("playlist doesn't exist");

			
		}else {
			
			System.out.println("You have no playlists yet");
		}
		
	}
	
	//edit playlist
	public void EditPlaylist(ArrayList <Artist> Artistlist) {
		if(Artistlist.isEmpty() || playLists.isEmpty()) {
			System.out.println("No Songs exist yet");
			
			
		}else {
			


			
			System.out.println("Type the name of Playlist you want to edit");
			for(Playlist p: playLists) {
				System.out.println(p.getName());
			}
			String name = scan.next();
			
			
			
			if(this.Search(name) != null) {

				System.out.println("1.Change playlist name");
				System.out.println("2.Add Songs");
				System.out.println("3.Remove Songs");
				System.out.println("4.Sort playlist in alphabetical order");
				
				switch(scan.nextInt()) {
				case 1:
					System.out.println("Enter new name");
					String newName = scan.next();
					this.Search(name).setName(newName);
					break;
				case 2:
				{
					if(!Artistlist.isEmpty()) {
						System.out.println("Type the name of the artist:");
						String artName = scan.next();
						
						System.out.println("Type the name of the song:");
						String soName = scan.next();
						
						for(Artist a: Artistlist) {
							if(a.getArtisticName().equals(artName)) {
								for(Song s : a.Songlist) {
									if(s.getSongName().equals(soName)) {
										Search(name).Add(s);
										break;
									}
								
							     }
								break;

							}
						}
						

					}else {
						System.out.println("no songs exist yet");
					}
					
					break;
				}
				case 3:				
				{
					if(!this.Search(name).Songlist.isEmpty()) {
						System.out.println("Enter the name of the song you want to remove");

						for(Song s: this.Search(name).Songlist) {
							System.out.println(s.getSongName());
						}
						
						
						String rSong = scan.next();
						for(Song s: this.Search(name).Songlist) {
							if(s.getSongName().equalsIgnoreCase(rSong)) {
								this.Search(name).Remove(s);
								break;
							}

						}
					}else {
						System.out.println("You have no songs in this playlist yet");
					}
					
					break;
				}
				case 4:
					Collections.sort(Search(name).Songlist, Comparator.comparing(Song::getSongName));
					break;
				default:
					break;
				}

			}
		}

		
	}
	
	//play song
	public void playsong() throws InterruptedException {
		System.out.println("1.Play from playlist");
		System.out.println("2.Play last played song");
		
		switch(scan.nextInt()) {
		case 1:{
			if(!this.playLists.isEmpty()) {
				
				for(Playlist p: playLists) {
					System.out.println(p.getName());
				}
				
				
				System.out.println("Type the name of Playlist");
				String name = scan.next();
	
				
				//playlist chosen
				if(this.Search(name) != null) {

					//show playlist
					int i = 0;
					for(Song s: this.Search(name).Songlist) {
						i++;
						System.out.println(i + ". "+ s.getSongName());
					}
					System.out.println("Type the song number");
					
					int sonum = scan.nextInt();
					System.out.println(Search(name).Songlist.get(sonum-1).getSongName());
					System.out.println(Search(name).Songlist.get(sonum-1).getAlbumName());
					System.out.println("by: " + Search(name).Songlist.get(sonum-1).getArtistName());
					System.out.println(Search(name).Songlist.get(sonum-1).getSongDuration());
	
					TimeUnit.SECONDS.sleep(Search(name).Songlist.get(sonum-1).getSongDuration());
					last = Search(name).Songlist.get(sonum-1);
					
				}else {
					System.out.println("no playlist with this name");
				}
				
				
				
			}else {
				System.out.println("You have no playlists yet");
			}
			break;
		}
		case 2:
			System.out.println(last.getSongName());
			System.out.println(last.getAlbumName());
			System.out.println(last.getArtistName());
			System.out.println(last.getSongDuration());

			TimeUnit.SECONDS.sleep(last.getSongDuration());
			
			break;
		default:
			break;
		
		}

	}
	

}
