package model;

public class Book {
    private final String name;
    private final String author;
    private final String publisher;
    private final String isbn;
    private final int price;
    private final boolean isAvailable;
    public int quantity;

    public Book(String name, String author, String publisher, String isbn, int price, int quantity) {
        this.name = name;
        this.author = author;
        this.publisher = publisher;
        this.isbn = isbn;
        this.price = price;
        this.isAvailable = true;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public String getPublisher() {
        return publisher;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Name: " + name + "\n" +
                "Author: " + author + "\n" +
                "Publisher: " + publisher + "\n" +
                "ISBN: " + isbn + "\n" +
                "Price: " + price + "\n" +
                "Quantity: " + quantity;
    }
}
