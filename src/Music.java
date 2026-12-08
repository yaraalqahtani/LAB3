import java.util.ArrayList;

public class Music extends Media {
private String artist;

public Music(String title,String auteur,String ISBN,double price,String artist){
    super(title,auteur,ISBN,price);
    this.artist=artist;
}


    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }
//    Methods:
//            · listen(User user): Allows users to listen to music.
public void listen(User user){
user.getPurchaseMediaList().add(this);
}

//            . generatePlaylist(List<Music> musicCatalog): Generates a playlist of
//    similar songs based on the artist (auteur).
    public ArrayList<Music>generatePlaylist(ArrayList<Music> musicCatalog){
    ArrayList<Music>newGeneratePlaylist =new ArrayList<>();
    for (Music music:musicCatalog) {
        if (this.getArtist().equalsIgnoreCase(music.getArtist())) {
            newGeneratePlaylist.add(music);
        }
    }
return newGeneratePlaylist;
    }





//            1. getMediaType(): return "Premium Music" if the price more than
//or equel 10, else return "Music".
    @Override
    public String getMediaType() {
    if (    getPrice()>=10){
        return "Premium Music";
    }else {
        return "Music";
    }
    }
//            2. toString().


    @Override
    public String toString() {
        return super.toString()+ " \nartist "+artist;
    }
}
