package library;

import library.Book.Book;
import users.User;

import java.util.Date;
import java.util.concurrent.TimeUnit;

public class FineManager {
    private static final double FINE_PER_DAY = 0.50;

    public static void calculateFine(User user, Book book) {
        if (book.getDueDate() != null && new Date().after(book.getDueDate())) {
            long diffInMillis = Math.abs(new Date().getTime() - book.getDueDate().getTime());
            long diff = TimeUnit.DAYS.convert(diffInMillis, TimeUnit.MILLISECONDS);
            user.addFine(diff * FINE_PER_DAY);
        }
    }
}
