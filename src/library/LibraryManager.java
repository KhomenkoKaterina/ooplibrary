package library;

import library.Book.Book;
import users.User;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class LibraryManager {
    private static LibraryManager instance;
    private List<Book> printBookList;
    private List<Book> electronicBookList;
    private List<User> userList;

    private LibraryManager() {
        printBookList = new ArrayList<>();
        electronicBookList = new ArrayList<>();
        userList = new ArrayList<>();
    }

    public static synchronized LibraryManager getInstance() {
        if (instance == null) {
            instance = new LibraryManager();
        }
        return instance;
    }

    public List<Book> getPrintBookList() {
        return printBookList;
    }

    public void setPrintBookList(List<Book> printBookList) {
        this.printBookList = printBookList;
    }

    public List<Book> getElectronicBookList() {
        return electronicBookList;
    }

    public void setElectronicBookList(List<Book> electronicBookList) {
        this.electronicBookList = electronicBookList;
    }

    public List<User> getUserList() {
        return userList;
    }

    public void setUserList(List<User> userList) {
        this.userList = userList;
    }

    public void addBook(Book book) {
        if ("Print".equals(book.getType())) {
            printBookList.add(book);
        } else if ("Electronic".equals(book.getType())) {
            electronicBookList.add(book);
        }
    }

    public boolean removeBook(Book book) {
        if ("Print".equals(book.getType())) {
            return printBookList.remove(book);
        } else if ("Electronic".equals(book.getType())) {
            return electronicBookList.remove(book);
        }
        return false;
    }

    public void borrowBook(User user, Book book) {
        if (!book.getAvailable()) {
            throw new IllegalStateException("Book is already borrowed.");
        }
        book.setAvailable(false);
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, 14);
        book.setDueDate(calendar.getTime());
        user.addBook(book);
    }

    public void returnBook(User user, Book book) {
        FineManager.calculateFine(user, book);
        book.setAvailable(true);
        book.setDueDate(null);
        user.removeBook(book);
    }

    public String downloadEBook(Book book) {
        if (book.getDownloadLink() == null || book.getDownloadLink().isEmpty()) {
            throw new IllegalStateException("No download link available for this book.");
        }
        return book.getDownloadLink();
    }
}
