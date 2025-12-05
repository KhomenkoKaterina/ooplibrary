package users;

import library.Book.Book;
import library.Book.Book;
import library.Book.Director;
import library.Book.ElectronicBookBuilder;
import library.LibraryManager;
import library.Utils;

import java.util.Scanner;

public class Admin extends User {
    private final LibraryManager libraryManager = LibraryManager.getInstance();

    public Admin(String username, String firstName, String lastName, String password, String email, String phoneNumber, String role) {
        super(username, firstName, lastName, password, email, phoneNumber, role);
    }

    @Override
    public boolean addNewBook(Scanner scanner) {
        System.out.println("Enter book title: ");
        String title = scanner.nextLine();
        System.out.println("Enter book author: ");
        String author = scanner.nextLine();
        System.out.println("Enter book genre: ");
        String genre = scanner.nextLine();
        System.out.println("Enter publication year: ");
        int year;
        try {
            year = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return false;
        }
        System.out.println("Enter number of pages: ");
        int pages;
        try {
            pages = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return false;
        }
        System.out.println("Enter ISBN: ");
        String isbn = scanner.nextLine();
        System.out.println("Enter description: ");
        String description = scanner.nextLine();

        Book newBook = new Book(title, author, genre, true, year, pages, "Print", isbn, description);
        libraryManager.addBook(newBook);
        System.out.println("Book added successfully!");
        return true;
    }

    private int UserChoice(Scanner scanner) {
        return Utils.getUserChoice(scanner);
    }

    @Override
    public boolean addElectronicBook(Scanner scanner) {
        Director director = new Director();
        System.out.println("Enter e-book title: ");
        String title = scanner.nextLine();
        System.out.println("Enter e-book author: ");
        String author = scanner.nextLine();
        System.out.println("Enter e-book genre: ");
        String genre = scanner.nextLine();
        System.out.println("Enter publication year: ");
        int year;
        try {
            year = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return false;
        }
        System.out.println("Enter number of pages: ");
        int pages;
        try {
            pages = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return false;
        }
        System.out.println("Enter ISBN: ");
        String isbn = scanner.nextLine();
        System.out.println("Enter description: ");
        String description = scanner.nextLine();
        System.out.println("Enter file format (e.g., PDF, EPUB): ");
        String fileFormat = scanner.nextLine();
        System.out.println("Enter file size in MB: ");
        double fileSize;
        try {
            fileSize = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return false;
        }
        System.out.println("Enter download link: ");
        String downloadLink = scanner.nextLine();

        Book newEBook = director.createElectronicBook(new ElectronicBookBuilder(), title, author, year, genre, pages, isbn,
                description, fileFormat, fileSize, downloadLink, false, 10, 0);
        libraryManager.addBook(newEBook);
        System.out.println("E-book added successfully!");
        return true;
    }

    @Override
    public boolean deleteBook(Scanner scanner) {
        System.out.println("Enter the number of the book to delete (1-" + libraryManager.getPrintBookList().size() + "): ");
        int bookIndex = UserChoice(scanner) - 1;

        if (bookIndex >= 0 && bookIndex < libraryManager.getPrintBookList().size()) {
            Book selectedBook = libraryManager.getPrintBookList().get(bookIndex);
            if (libraryManager.removeBook(selectedBook)) {
                System.out.println("Book '" + selectedBook.getTitle() + "' deleted successfully.");
                return true;
            }
        } else {
            System.out.println("Invalid book number.");
        }
        return false;
    }

    @Override
    public boolean deleteElectronicBook(Scanner scanner) {
        System.out.println("Enter the number of the e-book to delete (1-" + libraryManager.getElectronicBookList().size() + "): ");
        int bookIndex = UserChoice(scanner) - 1;

        if (bookIndex >= 0 && bookIndex < libraryManager.getElectronicBookList().size()) {
            Book selectedBook = libraryManager.getElectronicBookList().get(bookIndex);
            if (libraryManager.removeBook(selectedBook)) {
                System.out.println("E-book '" + selectedBook.getTitle() + "' deleted successfully.");
                return true;
            }
        } else {
            System.out.println("Invalid e-book number.");
        }
        return false;
    }

    @Override
    public boolean updateBook(Book book, Scanner scanner) {
        System.out.println("Updating book: " + book.getTitle());
        System.out.println("Enter new title: ");
        String newTitle = scanner.nextLine();
        book.setTitle(newTitle);
        return true;
    }

    @Override
    public boolean borrowBook(Book book) {
        if (book.getStatus()) {
            book.setAvailable(false);
            System.out.println("You have successfully borrowed the book: " + book.getTitle());
            return true;
        } else {
            System.out.println("The book '" + book.getTitle() + "' is already borrowed.");
            return false;
        }
    }

    @Override
    public boolean returnBook(Book book) {
        if (!book.getStatus()) {
            book.setAvailable(true);
            System.out.println("You have successfully returned the book: " + book.getTitle());
            return true;
        } else {
            System.out.println("This book was not borrowed.");
            return false;
        }
    }

    @Override
    public void descriptionOfBook(Book book) {
    }

    @Override
    public void statusOfBook(Book book) {
    }
}
