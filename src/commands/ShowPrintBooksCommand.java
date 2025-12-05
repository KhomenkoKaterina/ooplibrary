package commands;


import library.Book.ActionWithBook;
import library.LibraryManager;

import java.util.Scanner;

public class ShowPrintBooksCommand implements Command {
    private ActionWithBook userActions;
    private LibraryManager libraryManager;
    private Scanner scanner;

    public ShowPrintBooksCommand(ActionWithBook userActions, LibraryManager libraryManager, Scanner scanner) {
        this.userActions = userActions;
        this.libraryManager = libraryManager;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        System.out.println("Showing list of books...");
        int bookNumber = 1;
        for (var book : libraryManager.getPrintBookList()) {
            System.out.println("Book #" + bookNumber++);
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("Status: " + (book.getAvailable() ? "Available" : "Borrowed"));
            System.out.println("-------------------------");
        }
    }
}
