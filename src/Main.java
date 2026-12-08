import java.util.ArrayList;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

ArrayList<Review> r1=new ArrayList<>();
ArrayList<Review> r2=new ArrayList<>();


Book book1=new Book("نظرية الفستق","فهد الاحمدي","111",55.5,10,r1);
Book book2=new Book("Atomic habits","james","222",99.9,2,r2);

Movie movie1=new Movie("The Alchemist.","Paulo Coelho","9780062315007",16.00,240);
Movie movie2 = new Movie("Interstellar", "Paulo Coelho", "777", 50.0, 169);

Music music1=new Music("Thriller","Quincy Jones","9780743236263",15.99,"Michael ");
Music music2=new Music("Bad", "Quincy Jones", "888", 12.0, "Michael");

Novel novel1=new Novel("Clean Code","Robert C. Martin","9780132350884",45.50,12,r1,"Programming");
AcademicBook academicBook=new AcademicBook("Introduction to Algorithms","Thomas H. Cormen","9780262046305",55,6,r2,"Computer Science");

User user1=new User("YARA","yara@gmail.com", new ArrayList<>(),new ArrayList<>());
User user2=new User("SARA","sara@gmail.com", new ArrayList<>(),new ArrayList<>());

ArrayList<User>users=new ArrayList<>();
ArrayList<Media>medias=new ArrayList<>();
Store store1=new Store(users,medias);

users.add(user1);
users.add(user2);
medias.add(book1);
medias.add(book2);
medias.add(movie1);
medias.add(movie2);
medias.add(music1);
medias.add(music2);
medias.add(novel1);
medias.add(academicBook);
 store1.displayMedias();
 store1.displayUsers();

Book result =store1.searchBook("Atomic habits");
if (result!=null){
    System.out.println(result);
}else {
    System.out.println("book not found");
}
r1.add(new Review("sara",5," nice "));
r1.add(new Review("nora",4,"very good"));
    System.out.println(book1.getAverageRating());
    System.out.println(book1.isBestseller());
    System.out.println(book1.getMediaType());
    System.out.println(book1);

    book1.restock(5);
    System.out.println(book1.getStock());
    System.out.println(movie1.getMediaType());
    movie1.watch(user1);
    System.out.println(user1.getPurchaseMediaList());

    ArrayList<Movie>movieCatalog=new ArrayList<>();
    movieCatalog.add(movie1);


    movieCatalog.add(movie2);
    System.out.println(movie2.recommendSimilarMovies(movieCatalog));


    System.out.println(music1.getMediaType());
    System.out.println(music1);

music1.listen(user1);
    System.out.println(user1.getPurchaseMediaList());
    ArrayList<Music>musicCatalog=new ArrayList<>();

    musicCatalog.add(music1);
    musicCatalog.add(music2);
    System.out.println(music1.generatePlaylist(musicCatalog));

    System.out.println(novel1.getMediaType());
    System.out.println(novel1);
    System.out.println(novel1.getGenre());

    System.out.println(academicBook.getMediaType());
    System.out.println(academicBook);
    System.out.println(academicBook.getSubject());
    System.out.println("++++++++++++++++++++++++++++++++++++++++++++");
    user1.addToCart(movie1);
    user1.addToCart(book1);
    user1.addToCart(music1);
    System.out.println(user1.getShoppingCart());
user1.removeFromCart(movie1);
    System.out.println(user1.getShoppingCart());
    user1.addToCart(book1);
    user1.addToCart(movie1);
    user1.addToCart(music1);

    user1.checkout();

    System.out.println("Shopping Cart: " + user1.getShoppingCart());
    System.out.println("Purchased Media: " + user1.getPurchaseMediaList());
    System.out.println("Book Stock: " + book1.getStock());


}
