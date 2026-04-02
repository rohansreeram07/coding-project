package mediaRentalManager;

class Album extends Media {
    private final String artist;
    private final String songs; 

    Album(String title, int copiesAvailable, String artist, String songs) {
        super(title, copiesAvailable);
        this.artist = artist;
        this.songs = songs;
    }

    public String getArtist() {
        return artist;
    }

    public String getSongs() {
        return songs;
    }
}
