package users;

import library.Book.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class UserActionProxyTest {

    private User admin;
    private User ordinaryUser;
    private UserActionProxy adminProxy;
    private UserActionProxy ordinaryUserProxy;
    private Scanner scanner;

    @BeforeEach
    void setUp() {
        admin = UserFactory.createUser("admin", "Admin", "User", "password", "admin@example.com", "1234567890", "admin");
        ordinaryUser = UserFactory.createUser("user", "Ordinary", "User", "password", "user@example.com", "0987654321", "ordinary");
        adminProxy = new UserActionProxy(admin);
        ordinaryUserProxy = new UserActionProxy(ordinaryUser);
        InputStream in = new ByteArrayInputStream("".getBytes());
        scanner = new Scanner(in);
    }

    @Test
    void addNewBook_shouldReturnFalse_whenUserIsOrdinary() {
        assertFalse(ordinaryUserProxy.addNewBook(scanner));
    }

    @Test
    void deleteBook_shouldReturnFalse_whenUserIsOrdinary() {
        assertFalse(ordinaryUserProxy.deleteBook(scanner));
    }

    @Test
    void updateBook_shouldReturnFalse_whenUserIsOrdinary() {
        Book book = new Book("Title", "Author", "Genre", true, 2024, 100, "Print", "1234567890", "Description");
        assertFalse(ordinaryUserProxy.updateBook(book, scanner));
    }
}
