package Service;

import Model.Book;
import Model.Patron;

import java.util.*;
import java.util.logging.Logger;

public class LibraryManager {
    private static final Logger logger = Logger.getLogger(LibraryManager.class.getName());
    private Map<String, Book> inventory = new HashMap<>();
    private Map<String, List<Patron>> reservations = new HashMap<>();

    public void addBook(Book book) {
        inventory.put(book.getIsbn(), book);
        logger.info("Added: " + book.getTitle());
    }

    public void checkout(String isbn, Patron patron) {
        Book book = inventory.get(isbn);
        if (book != null && book.isAvailable()) {
            book.setAvailable(false);
            patron.addHistory(book);
            logger.info(patron.getName() + " checked out " + book.getTitle());
        } else {
            logger.warning("Checkout failed: Book unavailable.");
        }
    }

    public void returnBook(String isbn) {
        Book book = inventory.get(isbn);
        if (book != null) {
            book.setAvailable(true);
            logger.info("Returned: " + book.getTitle());
            notifyReservers(isbn);
        }
    }

    public void reserve(String isbn, Patron patron) {
        reservations.computeIfAbsent(isbn, k -> new ArrayList<>()).add(patron);
        logger.info(patron.getName() + " reserved " + isbn);
    }

    private void notifyReservers(String isbn) {
        if (reservations.containsKey(isbn)) {
            for (Patron p : reservations.get(isbn)) {
                System.out.println("NOTIFICATION to " + p.getName() + ": Book " + isbn + " is now available!");
            }
            reservations.remove(isbn);
        }
    }
}