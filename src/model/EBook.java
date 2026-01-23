package model;
import interfaces.Fine;
import interfaces.Valid;

public class EBook extends BookBase implements Valid, Fine {
    private double price;
    private Author author;

    public EBook(int id, String name, double price, Author author) {
        super(id, name);
        if (price <= 0) throw new IllegalArgumentException("Price must be positive");
        if (author == null) throw new IllegalArgumentException("Author cannot be null");
        this.price = price;
        this.author = author;
    }

    @Override
    public double fine() {
        return 0;
    }

    public void setAuthor(Author author) {
        if (author == null) throw new IllegalArgumentException("Author cannot be null");
        this.author = author;
    }

    public Author getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price <= 0) throw new IllegalArgumentException("Price must be positive");
        this.price = price;
    }

    @Override
    public String type() {
        return "Ebook";
    }

    @Override
    public boolean valid() {
        return getName() != null && !getName().trim().isEmpty() && price > 0 && author != null;
    }
}