package library;

import library.Book.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import users.OrdinaryUser;
import users.User;

import java.util.Calendar;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class LibraryManagerTest {

    private LibraryManager libraryManager;
    private User user;
    private Book printBook;
    private Book eBook;

    @BeforeEach
    public void setUp() {
        libraryManager = LibraryManager.getInstance();
        user = new OrdinaryUser("testuser", "Test", "User", "password", "test@example.com", "1234567890", "USER");
        printBook = new Book("The Hobbit", "J.R.R. Tolkien", "Fantasy", true, 1937, 310, "Print", "978-0-618-00221-4", "A great book");
        eBook = new Book("The Lord of the Rings", "J.R.R. Tolkien", "Fantasy", true, 1954, 1178, "Electronic", "978-0-618-12904-0", "An epic fantasy novel", "PDF", 5.0, "http://example.com/download", false, 10, 0);
        libraryManager.addBook(printBook);
        libraryManager.addBook(eBook);
    }

    @Test
    public void testBorrowBook() {
        libraryManager.borrowBook(user, printBook);
        assertFalse(printBook.getAvailable());
        assertNotNull(printBook.getDueDate());
        assertTrue(user.getBorrowedBooks().contains(printBook));
    }

    @Test
    public void testBorrowBookWhenAlreadyBorrowed() {
        libraryManager.borrowBook(user, printBook);
        assertThrows(IllegalStateException.class, () -> libraryManager.borrowBook(user, printBook));
    }

    @Test
    public void testReturnBook() {
        libraryManager.borrowBook(user, printBook);
        libraryManager.returnBook(user, printBook);
        assertTrue(printBook.getAvailable());
        assertNull(printBook.getDueDate());
        assertFalse(user.getBorrowedBooks().contains(printBook));
    }

    @Test
    public void testReturnBookWithFine() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, -1);
        printBook.setDueDate(calendar.getTime());
        printBook.setAvailable(false);
        user.addBook(printBook);
        libraryManager.returnBook(user, printBook);
        assertTrue(user.getFine() > 0);
    }

    @Test
    public void testDownloadEBook() {
        String downloadLink = libraryManager.downloadEBook(eBook);
        assertEquals("http://example.com/download", downloadLink);
    }

    @Test
    public void testDownloadEBookWithNoLink() {
        eBook.setDownloadLink(null);
        assertThrows(IllegalStateException.class, () -> libraryManager.downloadEBook(eBook));
    }
}
