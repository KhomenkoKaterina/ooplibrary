package users;

import library.Book.Book;
import java.util.Scanner;

public class OrdinaryUser extends User {

    public OrdinaryUser(String username, String firstName, String lastName, String password, String email, String phoneNumber, String role) {
        super(username, firstName, lastName, password, email, phoneNumber, role);
    }

    @Override
    public boolean addNewBook(Scanner scanner) {
        return false;
    }

    @Override
    public boolean addElectronicBook(Scanner scanner) {
        return false;
    }

    @Override
    public boolean deleteBook(Scanner scanner) {
        return false;
    }

    @Override
    public boolean deleteElectronicBook(Scanner scanner) {
        return false;
    }

    @Override
    public boolean updateBook(Book book, Scanner scanner) {
        return false;
    }

    @Override
    public boolean borrowBook(Book book) {
        if (book.getStatus()) {
            book.setAvailable(false);
            System.out.println("Congratulations, you have successfully borrowed: " + book.getTitle());
            return true;
        } else {
            System.out.println("Book is already borrowed.");
            return false;
        }
    }

    @Override
    public boolean returnBook(Book book) {
        if (!book.getStatus()) {
            book.setAvailable(true);
            System.out.println("Congratulations, you have successfully returned: " + book.getTitle());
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
