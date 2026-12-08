import java.util.ArrayList;

public class User {


    private String username;
    private String email;
    private ArrayList<Media> purchaseMediaList=new ArrayList<>();
    private ArrayList<Media> shoppingCart=new ArrayList<>();
    public User(String username,String email, ArrayList<Media> purchaseMediaList,ArrayList<Media> shoppingCart){
        this.username=username;
        this.email=email;
        this.purchaseMediaList=purchaseMediaList;
        this.shoppingCart=shoppingCart;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPurchaseMediaList(ArrayList<Media> purchaseMediaList) {
        this.purchaseMediaList = purchaseMediaList;
    }

    public ArrayList<Media> getPurchaseMediaList() {
        return purchaseMediaList;
    }

    public void setShoppingCart(ArrayList<Media> shoppingCart) {
        this.shoppingCart = shoppingCart;
    }

    public ArrayList<Media> getShoppingCart() {
        return shoppingCart;
    }

    public  void addToCart(Media media){
shoppingCart.add(media);
    }
    public  void removeFromCart(Media media){
        shoppingCart.remove(media);
    }
     public void checkout(){

             for (Media media : shoppingCart) {

                 if (media instanceof Book) {
                     Book book = (Book) media;
                     book.purchase(this);

                 } else {
                     purchaseMediaList.add(media);
                 }
             }

             shoppingCart.clear();
         }

//            . checkout(): Completes the purchase and updates purchased media list and
//    stock.





}
