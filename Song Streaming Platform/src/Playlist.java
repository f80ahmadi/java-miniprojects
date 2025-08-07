import java.util.ArrayList;

public class Playlist {
	
	private String Name;
	private String ListenerName;
	ArrayList<Song> Songlist = new ArrayList<Song>();
	
	
	public Playlist(String name, String listenerName) {
		super();
		Name = name;
		ListenerName = listenerName;
	}
	
	

	public String getName() {
		return Name;
	}



	public void setName(String name) {
		Name = name;
	}



	public String getListenerName() {
		return ListenerName;
	}



	public void setListenerName(String listenerName) {
		ListenerName = listenerName;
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
	
	//addsong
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
