package users;

import library.Book.Book;
import library.LibraryManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AdminTest {

    private LibraryManager libraryManager;
    private Admin admin;

    @BeforeEach
    public void setUp() {
        libraryManager = LibraryManager.getInstance();
        libraryManager.getPrintBookList().clear();
        libraryManager.getElectronicBookList().clear();
        admin = new Admin("admin", "Admin", "User", "password", "admin@example.com", "1234567890", "ADMIN");
    }

    @Test
    public void testAddNewBook() {
        String input = "The Hobbit\nJ.R.R. Tolkien\nFantasy\n1937\n310\n978-0-618-00221-4\nA great book\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        Scanner scanner = new Scanner(System.in);
        admin.addNewBook(scanner);
        assertEquals(1, libraryManager.getPrintBookList().size());
        Book book = libraryManager.getPrintBookList().get(0);
        assertEquals("The Hobbit", book.getTitle());
    }

    @Test
    public void testAddElectronicBook() {
        String input = "The Lord of the Rings\nJ.R.R. Tolkien\nFantasy\n1954\n1178\n978-0-618-12904-0\nAn epic fantasy novel\nPDF\n5.0\nhttp://example.com/download\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        Scanner scanner = new Scanner(System.in);
        admin.addElectronicBook(scanner);
        assertEquals(1, libraryManager.getElectronicBookList().size());
        Book book = libraryManager.getElectronicBookList().get(0);
        assertEquals("The Lord of the Rings", book.getTitle());
    }
}
