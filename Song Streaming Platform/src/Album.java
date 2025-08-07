import java.util.ArrayList;
import java.util.Scanner;

public class Album {
	
	private String name;
	private String aname;
	ArrayList<Song> Songlist = new ArrayList<Song>();
	Scanner scanner = new Scanner(System.in);
	
	public Album(String name, String aname) {
		super();
		this.name = name;
		this.aname = aname;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAname() {
		return aname;
	}

	public void setAname(String aname) {
		this.aname = aname;
	}

	
	
	//search song
	public Song Search(Song song) {
		for(Song s: Songlist) {
			if(s.equals(song)) {
				return s;
			}	
		}
		return null;	
	}
	
	//add song
	public boolean Add(Song s) {
		if(Search(s) == null) {
			Songlist.add(s);
			return true;
		}
		
		System.out.println("Song already exists.");
		return false;

	}

	//remove song
	public boolean Remove(Song s) {
		if(Search(s) == null) {
			System.out.println("Song doesn't exists");
			return false;
		}
		
		Songlist.remove(s);
		return true;
		
	}
	
	

}
