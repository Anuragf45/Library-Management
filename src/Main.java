import Model.Book;
import Model.Patron;
import Pattern.BookFactory;
import Service.LibraryManager;

public class Main {
    public static void main(String[] args) {
        //new lib
        LibraryManager library = new LibraryManager();

        // 1. Add Books using Factory
        Book b1 = BookFactory.createBook("123", "Effective Java", "Joshua Bloch");
        library.addBook(b1);

        // 2. Create Patron
        Patron alice = new Patron("P1", "Alice");

        // 3. Process
        library.checkout("123", alice);
        library.reserve("123", alice);
        library.returnBook("123");
    }
}