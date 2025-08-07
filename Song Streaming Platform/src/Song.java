
public class Song {
	
	
	private String SongName;
	private String AlbumName;
	private String ArtistName;
	private long SongDuration = 0;
	

	public Song(String songName, String artistName, long songDuration) {
		super();
		SongName = songName;
		ArtistName = artistName;
		SongDuration = songDuration;
	}

	public Song(String songName, String albumName, String artistName, long songDuration) {
		super();
		SongName = songName;
		AlbumName = albumName;
		ArtistName = artistName;
		SongDuration = songDuration;
	}

	public String getSongName() {
		return SongName;
	}

	public void setSongName(String songName) {
		SongName = songName;
	}

	public String getAlbumName() {
		return AlbumName;
	}

	public void setAlbumName(String albumName) {
		AlbumName = albumName;
	}

	public String getArtistName() {
		return ArtistName;
	}

	public void setArtistName(String artistName) {
		ArtistName = artistName;
	}

	public long getSongDuration() {
		return SongDuration;
	}

	public void setSongDuration(long songDuration) {
		SongDuration = songDuration;
	}

}
