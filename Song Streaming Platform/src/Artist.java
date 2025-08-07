import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Artist extends User {
	

	private String ArtisticName = "unknown";
	ArrayList<Album> Albumlist = new ArrayList<Album>();
	ArrayList<Song> Songlist = new ArrayList<Song>();
	Scanner scan = new Scanner(System.in);
	
	public Artist(String username, String password, String firstname, String lastname, String gender, LocalDate dateofbirth, int type) {
		super(username, password,firstname,lastname, gender, dateofbirth, type);
		// TODO Auto-generated constructor stub
	}



	public String getArtisticName() {
		return ArtisticName;
	}


	public void setArtisticName(String artisticName) {
		ArtisticName = artisticName;
	}


	public Album Search(String albumname) {
		for(Album a: Albumlist) {
			if(a.getName().equalsIgnoreCase(albumname)) {
				return a;
			}	
		}
		return null;	
	}
	

	//create song
	public void CreateSong() {
		System.out.println("Song name:");
		String sname = scan.next();
		
		System.out.println("Song duration:");
		long d = scan.nextLong();
		
		boolean exists = false;

		for(Song s : Songlist) {
			if(s.getSongName().equals(sname)) {
				System.out.println("Song Already exists");
				exists = true;
				break;
			}
		}

		if(Songlist.isEmpty() || !exists) {
			Song news = new Song(sname,this.getArtisticName(), d);
			Songlist.add(news);
			System.out.println("Song " + sname + " by " + this.getArtisticName() + " successfuly created");

		}
			
			


		
		
	}
	
	//remove song
	public void removeSong() {
		

		boolean removed = false;
		
		if(!Songlist.isEmpty()) {
			
			System.out.println("Song name:");
			String sname = scan.next();
			
			
			for(Song s: Songlist) {
				System.out.println(s.getSongName());
			}
			
			for(Song s : Songlist) {
				if(s.getSongName().equals(sname)) {
					Songlist.remove(s);
					removed = true;
					System.out.println("Song removed");
					break;
				}
			}
			
			if(!removed)
				System.out.println("Song doesn't exist");

			
		}else {
			
			System.out.println("You have no songs yet");
		}
		
	}

	//create album
	public void CreateAlbum() {
		System.out.println("Album name:");
		String aname = scan.next();
		
		boolean exists = false;

		for(Album a : Albumlist) {
			if(a.getName().equals(aname)) {
				System.out.println("Album Already exists");
				exists = true;
				break;
			}
		}

		if(Albumlist.isEmpty() || !exists) {
			Album newa = new Album(aname, this.getArtisticName());
			Albumlist.add(newa);
			System.out.println("Album " + aname + " by " + this.getArtisticName() + " successfuly created");

		}
		
		
	}
	//remove album
	public void removeAlbum() {
		

		if(!Albumlist.isEmpty()) {
			
			System.out.println("Album name:");
			String aname = scan.next();
			
			boolean removed = false;
			
			for(Album a : Albumlist) {
				System.out.println(a.getName());
			}
			
			
			for(Album a : Albumlist) {
				if(a.getAname().equals(aname)) {
					Albumlist.remove(a);
					removed = true;
					System.out.println("Album removed");
					break;
				}
			}
			
			if(!removed)
				System.out.println("Album doesn't exist");

			
		}else {
			System.out.println("You have no albums yet");
		}
		
	}
	
	//edit album ---> change name + add/remove song
	public void Edit() {
		if(Albumlist.isEmpty()) {
			System.out.println("Artist has no albums yet. Create an album.");
			
			
		}else {
			System.out.println("Type the name of the album you want to edit");
			for(Album a: Albumlist) {
				System.out.println(a.getName());
			}
			
			String name = scan.next();
			if(this.Search(name) != null) {

				System.out.println("1.Change Album name");
				System.out.println("2.Add Songs");
				System.out.println("3.Remove Songs");
				
				switch(scan.nextInt()) {
				case 1:
					System.out.println("Enter new name");
					String newName = scan.next();
					this.Search(name).setName(newName);
					break;
				case 2:
				{
					if(!Songlist.isEmpty()) {
						
						System.out.println("Enter the name of the song you want to add");
						//shows artists songs 
						for(Song s: Songlist) {
							System.out.println(s.getSongName());
						}
						String songName = scan.next();
						for(Song s: Songlist) {
							if(s.getSongName().equalsIgnoreCase(songName)) {
								this.Search(name).Add(s);
								s.setAlbumName(name);
							}

						}
					}else {
						System.out.println("you have no songs yet");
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
								s.setAlbumName(null);
								break;
							}

						}
					}else {
						System.out.println("You have no songs in this album yet");
					}
					
					break;
				}
				default:
					break;
				}

				


				
			}

		}
	}





}
