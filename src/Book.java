//670610780 Wimwipa Duchanee

public class Book {

    private String title;
    private String author;
    private double price;

    public Book() {
        this("Unknown", "Unknown", 0.0);
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String getDetails() {
        return "Title: " + this.title
                + ", Author: " + this.author
                + ", Price: " + this.price;
    }
    
    public void updatePrice(double newPrice) {
        if (newPrice >= 0) {
            this.price = newPrice;
        } else {
            System.out.println("Invalid price!");
        }
    }
    public void applyDiscount(double discountPercentage) {

        if (discountPercentage <= 0.00 || discountPercentage >= 100.00) {
            System.out.println("Invalid discount percentage!");
            return;
        }
        this.price = this.price * (1 - discountPercentage / 100);

        System.out.println("Discount applied: " + discountPercentage + "%");
        System.out.println("Updated price: " + this.price);
    }
}