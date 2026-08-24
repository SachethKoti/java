
    class Book {
    String name;
    String author;
    double price;
    int copies;
    void buy() {
        copies--;
    } 
    void restock(int noOfCopies) {
        copies += noOfCopies;
    }
    void discount(float discount) {
        price -= price * discount;
    }
}
public class HimalayaBookStore {
    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book();
        Book b3 = new Book();
        Book b4 = new Book();
        b1.name = "Let Us C";
        b1.author = "Yashwant Kanetkar";
        b1.price = 600;
        b1.copies = 1000;
        b2.name = "The Last Queen";
        b2.author = "Chitra Banerjee Divakaruni";
        b2.price = 0;   
        b2.copies = 900;
        b3.name = "Wings of Fire";
        b3.author = "A. P. J. Abdul Kalam";
        b3.price = 0;      
        b3.copies = 800;
        b4.name = "Palace of Illusions";
        b4.author = "Chitra Banerjee Divakaruni";
        b4.price = 0;     
        b4.copies = 700;
        System.out.println("Himalaya Book Store");
        System.out.println("-------------------");
        System.out.println(b1.name + " by " + b1.author +
                " costs " + b1.price + " and has " + b1.copies + " copies.");
        System.out.println(b2.name + " by " + b2.author +
                " has " + b2.copies + " copies.");
        System.out.println(b3.name + " by " + b3.author +
                " has " + b3.copies + " copies.");
        System.out.println(b4.name + " by " + b4.author +
                " has " + b4.copies + " copies.");
    }

}
