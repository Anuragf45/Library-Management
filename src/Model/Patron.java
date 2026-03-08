package Model;

import java.util.ArrayList;
import java.util.List;

public class Patron {
    private String id, name;
    private List<Book> history = new ArrayList<>();

    public Patron(String id, String name) { this.id = id; this.name = name; }
    public String getName() { return name; }
    public void addHistory(Book book) { history.add(book); }
}
