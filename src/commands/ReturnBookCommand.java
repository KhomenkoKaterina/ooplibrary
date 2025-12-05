package commands;

import library.Book.Book;
import library.LibraryManager;
import users.User;

import java.util.Scanner;

public class ReturnBookCommand implements Command {
    private LibraryManager libraryManager;
    private User currentUser;
    private Scanner scanner;

    public ReturnBookCommand(LibraryManager libraryManager, User currentUser, Scanner scanner) {
        this.libraryManager = libraryManager;
        this.currentUser = currentUser;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        System.out.println("Enter the number of the book to return (1-" + currentUser.getBorrowedBooks().size() + "): ");
        int bookIndex = Integer.parseInt(scanner.nextLine()) - 1;

        if (bookIndex >= 0 && bookIndex < currentUser.getBorrowedBooks().size()) {
            Book selectedBook = currentUser.getBorrowedBooks().get(bookIndex);
            libraryManager.returnBook(currentUser, selectedBook);
            System.out.println("You have successfully returned the book: " + selectedBook.getTitle());
        } else {
            System.out.println("Invalid book number.");
        }
    }
}
