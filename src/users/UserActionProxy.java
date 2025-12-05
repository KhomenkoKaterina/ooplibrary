package users;


import library.Book.ActionWithBook;
import library.Book.Book;

import java.util.Scanner;

public class UserActionProxy implements ActionWithBook {
    private User user;

    public UserActionProxy(User user) {
        this.user = user;
    }



    @Override
    public boolean addNewBook(Scanner scanner) {
        if (user.getRole().equals("admin")) {
            return user.addNewBook(scanner);
        } else {
            System.out.println("You do not have permission to add a book.");
            return false;
        }
    }

    @Override
    public boolean addElectronicBook(Scanner scanner) {
        if (user.getRole().equals("admin")) {
            return user.addElectronicBook(scanner);
        } else {
            System.out.println("You do not have permission to add an e-book.");
            return false;
        }
    }

    @Override
    public boolean deleteBook(Scanner scanner) {
        if (user.getRole().equals("admin")) {
            return user.deleteBook(scanner);
        } else {
            System.out.println("You do not have permission to delete a book.");
            return false;
        }
    }

    @Override
    public boolean deleteElectronicBook(Scanner scanner) {
        if (user.getRole().equals("admin")) {
            return user.deleteElectronicBook(scanner);
        } else {
            System.out.println("You do not have permission to delete an e-book.");
            return false;
        }
    }

    @Override
    public boolean updateBook(Book book, Scanner scanner) {
        if (user.getRole().equals("admin")) {
            return user.updateBook(book, scanner);
        } else {
            System.out.println("You do not have permission to update a book.");
            return false;
        }
    }

    @Override
    public boolean borrowBook(Book book) {
        return user.borrowBook(book);
    }

    @Override
    public boolean returnBook(Book book) {
        return user.returnBook(book);
    }

    @Override
    public void descriptionOfBook(Book book) {
        user.descriptionOfBook(book);
    }

    @Override
    public void statusOfBook(Book book) {
        user.statusOfBook(book);
    }
}
