//680610767 Prapungkron Yodphet
public class Book {
    String title;
    String author;
    double price;

    public Book() {
        this("unknow title","unknow author", 0.0);

    }
    public Book(String title, String author, double price){
        this.title = title;
        this.author = author;
        if(price > 0)
        this.price = price;

    }
    public  String getDetail(){

        return "Title:" + this.title + "\n" +
                "Author: " + this.author + "\n" +
                "Price: " + this.price;
    }
    public void updatePrice(double newPrice) {
        if(newPrice > 0)
        this.price = newPrice;
    }
    public void applyDiscount(double discountPercentage){
        if(discountPercentage > 0.00 && discountPercentage < 100.00){
            double discountAmout = this.price * (discountPercentage/100);
            this.price = this.price - discountAmout;
            System.out.println("The discount of this book = " + discountPercentage + "% | New price = " + this.price);
        }else{
            System.out.println("Error: invalid discount ");
        }
    }
}
