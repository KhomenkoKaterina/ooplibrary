package library.Book;

import java.util.Date;

public class Book {
    private Date dueDate;
    private String title;
    private String author;
    private String genre;
    private boolean available;
    private int year;
    private int pages;
    private String type;
    private String isbn;
    private String description;

    // Додаткові поля для електронних книг
    private String fileFormat;     // PDF, EPUB тощо
    private double fileSizeMB;     // розмір файлу
    private String downloadLink;   // лінк на завантаження
    private boolean drmProtected;  // DRM захист
    private int maxDownloads;      // ліміт завантажень
    private int currentDownloads;  // вже завантажено

    public Book(String title, String author, String genre, boolean available, int year, int pages,
                String type, String isbn, String description) {
        this(title, author, genre, available, year, pages, type, isbn, description,
                null, 0.0, null, false, 0, 0, null);
    }

    public Book(String title, String author, String genre, boolean available, int year, int pages,
                String type, String isbn, String description,
                String fileFormat, double fileSizeMB, String downloadLink,
                boolean drmProtected, int maxDownloads, int currentDownloads) {
        this(title, author, genre, available, year, pages, type, isbn, description,
                fileFormat, fileSizeMB, downloadLink, drmProtected, maxDownloads, currentDownloads, null);
    }

    public Book(String title, String author, String genre, boolean available, int year, int pages,
            String type, String isbn, String description,
            String fileFormat, double fileSizeMB, String downloadLink,
            boolean drmProtected, int maxDownloads, int currentDownloads, Date dueDate) {
    this.title = title;
    this.author = author;
    this.genre = genre;
    this.available = available;
    this.year = year;
    this.pages = pages;
    this.type = type;
    this.isbn = isbn;
    this.description = description;
    this.fileFormat = fileFormat;
    this.fileSizeMB = fileSizeMB;
    this.downloadLink = downloadLink;
    this.drmProtected = drmProtected;
    this.maxDownloads = maxDownloads;
    this.currentDownloads = currentDownloads;
    this.dueDate = dueDate;
}
    public boolean reserve() {
        if (this.available) {
            this.available = false; // Книга більше не доступна

            return true;
        }
        return false;}

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public String getGenre() {
        return genre;

    }
    public void setGenre(String genre) {
        this.genre = genre;
    }
    public boolean getAvailable() {
        return available;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }
    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }
    public int getPages() {
        return pages;
    }
    public void setPages(int pages) {
        this.pages = pages;
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }

    public String getIsbn() {
        return isbn;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getFileFormat() {
        return fileFormat;
    }
    public void setFileFormat(String fileFormat) {
        this.fileFormat = fileFormat;
    }
    public double getFileSizeMB() {
        return fileSizeMB;
    }
    public void setFileSizeMB(double fileSizeMB) {
        this.fileSizeMB = fileSizeMB;
    }
    public String getDownloadLink() {
        return downloadLink;
    }
    public void setDownloadLink(String downloadLink) {
        this.downloadLink = downloadLink;
    }
    public boolean isDrmProtected() {
        return drmProtected;
    }
    public void setDrmProtected(boolean drmProtected) {
        this.drmProtected = drmProtected;
    }
    public int getMaxDownloads() {
        return maxDownloads;
    }
    public void setMaxDownloads(int maxDownloads) {
        this.maxDownloads = maxDownloads;
    }
    public int getCurrentDownloads() {
        return currentDownloads;
    }
    public void setCurrentDownloads(int currentDownloads) {
        this.currentDownloads = currentDownloads;
    }
    public Date getDueDate() {
        return dueDate;
    }
    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }
    @Override
    public String toString() {
        return "Book" +
                "Title: " + title +
                ", Author: " + author +
                ", Gener: " + genre +
                ", available: " + available +
                ", Year: " + year +
                ", Isbn: " + isbn +
                ", Description: " + description;
    }

    public boolean getStatus() {
        return this.available;
    }
}
