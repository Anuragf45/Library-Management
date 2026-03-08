package Pattern;

import Model.Book;

public class BookFactory {
    public static Book createBook(String isbn, String title, String author) {
        return new Book(isbn, title, author);
    }
}
