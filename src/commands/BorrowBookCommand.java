package commands;

import library.Book.Book;
import library.LibraryManager;
import users.User;

import java.util.Scanner;

public class BorrowBookCommand implements Command {
    private LibraryManager libraryManager;
    private User currentUser;
    private Scanner scanner;

    public BorrowBookCommand(LibraryManager libraryManager, User currentUser, Scanner scanner) {
        this.libraryManager = libraryManager;
        this.currentUser = currentUser;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        System.out.println("Enter the number of the book to borrow (1-" + libraryManager.getPrintBookList().size() + "): ");
        int bookIndex = Integer.parseInt(scanner.nextLine()) - 1;

        if (bookIndex >= 0 && bookIndex < libraryManager.getPrintBookList().size()) {
            Book selectedBook = libraryManager.getPrintBookList().get(bookIndex);
            try {
                libraryManager.borrowBook(currentUser, selectedBook);
                System.out.println("You have successfully borrowed the book: " + selectedBook.getTitle());
            } catch (IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("Invalid book number.");
        }
    }
}
