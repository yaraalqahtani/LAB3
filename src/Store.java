import java.util.ArrayList;

public class Store {
    private ArrayList<User>users=new ArrayList<>();
    private ArrayList<Media>medias=new ArrayList<>();

public Store(ArrayList<User>user,ArrayList<Media>media){
    this.medias=media;
    this.users=user;
}

//
//    . addUser(User user): Adds a user to the list of users.
    public void addUser(User user){
        users.add(user);
    }
//    displayUsers(): Displays a list of registered users.
    public ArrayList<User>displayUsers(){
for (User user:users){
    System.out.println(user);
}return users;
    }

//            . addMedia(Media media): Adds a media to the list of medias.
    public void addMedia (Media media){
medias.add(media);
    }
//            . displayMedias(): Displays a list of Available medias.
    public ArrayList<Media>displayMedias(){
for (Media media:medias){
    System.out.println(media);
}return medias;
    }

// . searchBook(String title): Searches for a book by title and returns it if found.
public Book searchBook(String title) {
    for (Media m : medias) {
        if (m instanceof Book) {
            Book book = (Book) m;
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
    }
    return null;
}




}
