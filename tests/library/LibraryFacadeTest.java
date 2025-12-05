package library;

import commands.*;
import exceptions.UserNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import users.User;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class LibraryFacadeTest {

    private LibraryFacade libraryFacade;
    private User user;

    @BeforeEach
    void setUp() {
        InputStream in = new ByteArrayInputStream("".getBytes());
        Scanner scanner = new Scanner(in);
        libraryFacade = new LibraryFacade(scanner);
        user = new users.OrdinaryUser("testuser", "Test", "User", "password", "test@example.com", "1234567890", "USER");
    }

    @Test
    void findUser_shouldThrowUserNotFoundException_whenUserNotFound() {
        assertThrows(UserNotFoundException.class, () -> {
            libraryFacade.findUser("nonexistentuser", "password");
        });
    }

    @Test
    void findUser_shouldReturnUser_whenUserExists() throws UserNotFoundException {
        User user = libraryFacade.findUser("kate", "123");
        assertNotNull(user);
        assertEquals("kate", user.getUsername());
    }

    @Test
    public void testDownloadEBookCommand() {
        String input = "1\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        Scanner scanner = new Scanner(System.in);
        DownloadEBookCommand command = new DownloadEBookCommand(LibraryManager.getInstance(), scanner);
        command.execute();
    }

    @Test
    public void testViewFinesCommand() {
        ViewFinesCommand command = new ViewFinesCommand(LibraryManager.getInstance());
        command.execute();
    }

    @Test
    public void testViewMyFinesCommand() {
        ViewMyFinesCommand command = new ViewMyFinesCommand(user);
        command.execute();
    }

    @Test
    public void testBorrowBookCommand() {
        String input = "1\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        Scanner scanner = new Scanner(System.in);
        BorrowBookCommand command = new BorrowBookCommand(LibraryManager.getInstance(), user, scanner);
        command.execute();
    }

    @Test
    public void testReturnBookCommand() {
        String input = "1\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        Scanner scanner = new Scanner(System.in);
        ReturnBookCommand command = new ReturnBookCommand(LibraryManager.getInstance(), user, scanner);
        command.execute();
    }
}
