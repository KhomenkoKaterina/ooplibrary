package library;

import library.Book.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import users.OrdinaryUser;
import users.User;

import java.util.Calendar;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FineManagerTest {

    private User user;
    private Book book;

    @BeforeEach
    public void setUp() {
        user = new OrdinaryUser("testuser", "Test", "User", "password", "test@example.com", "1234567890", "USER");
        book = new Book("The Hobbit", "J.R.R. Tolkien", "Fantasy", true, 1937, 310, "Print", "978-0-618-00221-4", "A great book");
    }

    @Test
    public void testCalculateFine() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, -10);
        book.setDueDate(calendar.getTime());
        FineManager.calculateFine(user, book);
        assertEquals(5.0, user.getFine(), 0.01);
    }

    @Test
    public void testCalculateFineWithNoDueDate() {
        FineManager.calculateFine(user, book);
        assertEquals(0.0, user.getFine(), 0.01);
    }

    @Test
    public void testCalculateFineWithDueDateInFuture() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, 10);
        book.setDueDate(calendar.getTime());
        FineManager.calculateFine(user, book);
        assertEquals(0.0, user.getFine(), 0.01);
    }
}
