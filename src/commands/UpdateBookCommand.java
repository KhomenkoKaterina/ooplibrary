package commands;


import library.Book.ActionWithBook;
import library.LibraryManager;
import library.Utils;

import java.util.Scanner;

public class UpdateBookCommand implements Command {
    private ActionWithBook userActions;
    private LibraryManager libraryManager;
    private Scanner scanner;

    public UpdateBookCommand(ActionWithBook userActions, LibraryManager libraryManager, Scanner scanner) {
        this.userActions = userActions;
        this.libraryManager = libraryManager;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        System.out.println("Enter the number of the book to update: ");
        int bookIndex =  UserChoice(scanner) - 1;
        if (bookIndex >= 0 && bookIndex < libraryManager.getPrintBookList().size()) {
            userActions.updateBook(libraryManager.getPrintBookList().get(bookIndex), scanner);
        } else {
            System.out.println("Invalid book number.");
        }
    }

    private int UserChoice(Scanner scanner) {
        return Utils.getUserChoice(scanner);
    }
}
