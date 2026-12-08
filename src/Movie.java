import java.util.ArrayList;


public class Movie extends Media{
    private int duration;


  public Movie(String title,String auteur,String ISBN,double price,int duration){
super(title,auteur,ISBN,price);
this.duration=duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    //    watch(User user):void
    public void watch(User user){
user.getPurchaseMediaList().add(this);
    }


//    recommendSimilarMovies( List<Movie>movieCatalog):List<Movie>
public ArrayList<Movie> recommendSimilarMovies(ArrayList<Movie> movieCatalog) {
    ArrayList<Movie> SimilarMovies = new ArrayList<>();
    for (Movie movie : movieCatalog) {
        if (this.getAuteur().equals(movie.getAuteur())) {
            SimilarMovies.add(movie);

        }
    }return SimilarMovies;
}

    @Override
    public String getMediaType() {
        if(duration>=120){
           return "Long movie";
        }
        return " Movie";
    }

//    to String():String


    @Override
    public String toString() {
        return super.toString()+" duration "+duration;
    }
}
