package users;

import library.Book.ActionWithBook;
import library.Book.Book;

import java.util.ArrayList;
import java.util.List;

public abstract class User implements ActionWithBook {

    private int ID;
    private String username;
    private String firstName;
    private String lastName;
    private String Email;
    private String phoneNumber;
    private String Password;
    private String role;
    private List<Book> borrowedBooks;
    private double fine;


    public User(String username, String firstName, String lastName, String password, String email, String phoneNumber, String role) {
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.Password = password;
        this.Email = email;
        this.phoneNumber = phoneNumber;
        this.role = role;
        this.borrowedBooks = new ArrayList<>();
        this.fine = 0.0;
    }



    public User() {
        this.borrowedBooks = new ArrayList<>();
        this.fine = 0.0;
    }

    public int getID() {
        return ID;
    }
    public void setID(int ID) {
        this.ID = ID;
    }
    public String getUsername() {return username;}
    public void setUsername(String username) {this.username = username;}
    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getEmail() {
        return Email;
    }
    public void setEmail(String email) {
        this.Email = email;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public String getPassword() {
        return Password;
    }
    public void setPassword(String password) {
        this.Password = password;
    }
    public String getRole() {
        return role;
    }
    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }
    public void setBorrowedBooks(List<Book> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }
    public double getFine() {
        return fine;
    }
    public void setFine(double fine) {
        this.fine = fine;
    }
    public void addFine(double amount) {
        this.fine += amount;
    }
    public void addBook(Book book) {
        this.borrowedBooks.add(book);
    }
    public void removeBook(Book book) {
        this.borrowedBooks.remove(book);
    }
}
