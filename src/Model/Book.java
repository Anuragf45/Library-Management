package Model;

import java.util.ArrayList;
import java.util.List;

public class Book {
    private String isbn, title, author;
    private boolean isAvailable = true;

    public Book(String isbn, String title, String author) {
        this.isbn = isbn; this.title = title; this.author = author;
    }
    // Getters and Setters
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
}

