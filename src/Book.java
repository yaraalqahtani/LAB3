import java.util.ArrayList;

public class Book extends Media {
    private int stock = 1;
    private ArrayList<Review> reviews = new ArrayList<>();

    public Book(String title, String auteur, String ISBN, double price, int stock, ArrayList<Review> reviews) {
        super(title, auteur, ISBN, price);
        this.stock = stock;
        this.reviews = reviews;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getStock() {
        return stock;
    }

    //    . addReview(Review reviews): Adds a review to the book's list.
    public void addReview(Review review) {
        reviews.add(review);

    }

    //            . getAverageRating(): Calculates and returns the average rating.
    public double getAverageRating() {
        if (reviews.size() == 0) {
            return 0;
        }
        double sum = 0;
        for (Review r : reviews) {
            sum = r.getRating() + sum;

        }

        return sum / reviews.size();
    }

    // . purchase(User user): Allows users to add the book to the purchased list and
//    decrease book stock by 1.
    public void purchase(User user) {
        if (stock > 0) {
            user.getPurchaseMediaList().add(this);
            stock--;
        }
    }

    //   . isBestseller(): This method checks if a book is a bestseller based on criteria
//    such as if its average rating more than or equal 4.5.
    public boolean isBestseller() {
        if (getAverageRating() < 4.5) {
            return false;
        } else return true;
    }

    //   . restock(int quantity): This method allows for restocking a book by
//    increasing its quantity in stock. It also prints a message to inform about the
//    restocking.
    public void restock(int quantity) {
        stock += quantity;
        System.out.println(" restocked " + quantity);
    }

    //
//            1. getMediaType(): return "Bestselling Book" if Average Rating more
//    than or equel 4.5, else return "Book".
    @Override
    public String getMediaType() {
        if (isBestseller()){
            return "Bestselling Book";
    }else {return "Book";}
    }


    @Override
    public String toString() {
        return super.toString() +" The stock " +stock+"  The AverageRating "+getAverageRating();
    }
}
