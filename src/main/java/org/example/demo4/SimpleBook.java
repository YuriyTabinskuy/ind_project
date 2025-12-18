
package org.example.demo4;

public class SimpleBook {
    public String title;
    public String author;
    public String description;
    public double price;
    public String genre;
    public boolean isInShoppingList;

    public SimpleBook(String title, String author, String description, double price, String genre, boolean isInShoppingList) {
        this.title = title;
        this.author = author;
        this.description = description;
        this.price = price;
        this.genre = genre;
        this.isInShoppingList = isInShoppingList;
    }

    public SimpleBook(String title, String author, String description, double price, String genre) {
        this(title, author, description, price, genre, false);
    }

    public String getGenre() {
        return genre;
    }
}