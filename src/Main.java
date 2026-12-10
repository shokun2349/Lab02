import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {
        Book pasapatee = new Book("PasaPatee", "Somchaai Saetang", 199);
        System.out.println(pasapatee.getDetail());
        pasapatee.updatePrice(-1990000);
        System.out.println(pasapatee.getDetail());

        Book blank = new Book();
        System.out.println(blank.getDetail());
        Book unknownBook = new Book();
        System.out.println(unknownBook.getDetail());

        Book hp1Book = new Book("Harry Potter and the Philosopher\'s Stone", "J.K. Rowling", 350.00);
        System.out.println(hp1Book.getDetail());

        hp1Book.updatePrice(32000.00);
        System.out.println(hp1Book.getDetail());

        Book godbook = new Book("OHH my god", "Prapungkron", 199999);
        System.out.println(godbook.getDetail());
        godbook.applyDiscount(20.00);
        System.out.println(godbook.getDetail());
        Book novel = new Book("the white night", "Dostoevsky", 150);
        System.out.println(novel.getDetail());
        novel.applyDiscount(-20);
        System.out.println(novel.getDetail());
    }
}
