package library.Book;

import java.util.Scanner;

public interface ActionWithBook {
    boolean addNewBook(Scanner scanner);
    boolean deleteBook(Scanner scanner);
    boolean updateBook(Book book, Scanner scanner);
    boolean borrowBook(Book book);
    boolean returnBook(Book book);
    void descriptionOfBook(Book book);
    void statusOfBook(Book book);
    boolean addElectronicBook(Scanner scanner);
    boolean deleteElectronicBook(Scanner scanner);
}
