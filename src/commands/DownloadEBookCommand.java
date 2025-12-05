package commands;

import library.Book.Book;
import library.LibraryManager;

import java.util.Scanner;

public class DownloadEBookCommand implements Command {
    private LibraryManager libraryManager;
    private Scanner scanner;

    public DownloadEBookCommand(LibraryManager libraryManager, Scanner scanner) {
        this.libraryManager = libraryManager;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        System.out.println("Enter the number of the e-book to download (1-" + libraryManager.getElectronicBookList().size() + "): ");
        int bookIndex = Integer.parseInt(scanner.nextLine()) - 1;

        if (bookIndex >= 0 && bookIndex < libraryManager.getElectronicBookList().size()) {
            Book selectedBook = libraryManager.getElectronicBookList().get(bookIndex);
            try {
                String downloadLink = libraryManager.downloadEBook(selectedBook);
                System.out.println("Downloading e-book from: " + downloadLink);
            } catch (IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("Invalid e-book number.");
        }
    }
}
