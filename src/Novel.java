import java.util.ArrayList;

public class Novel extends Book{
    private String genre;
    public Novel(String title, String auteur, String ISBN, double price, int stock, ArrayList<Review> reviews, String genre){
        super(title,auteur,ISBN,price,stock,reviews);
        this.genre=genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getGenre() {
        return genre;
    }

    @Override
    public String getMediaType() {
       if(isBestseller()){
           return "Bestselling Novel ";
       }else {return " Novel ";}
    }


    @Override
    public String toString() {
        return super.toString()+" \ngenre "+genre;
    }
}
