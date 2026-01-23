package model;

public class Author {
    private String name;
    public Author(String name) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException();
        this.name = name;
    }
    public String getName() {return name;}
}
