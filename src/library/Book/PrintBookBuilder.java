package library.Book;


public class PrintBookBuilder implements Builder {
    private String title;
    private String author;
    private String genre;
    private boolean available = true;
    private int year;
    private int pages;
    private String isbn;
    private String description;

    @Override
    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public void setPages(int pages) {
        this.pages = pages;
    }

    @Override
    public void setISBN(String isbn) {
        this.isbn = isbn;
    }

    @Override
    public Builder title(String title) {
        this.title = title;
        return this;
    }

    @Override
    public Builder author(String author) {
        this.author = author;
        return this;
    }

    @Override
    public Builder year(int year) {
        this.year = year;
        return this;
    }

    @Override
    public Builder pages(int pages) {
        this.pages = pages;
        return this;
    }

    @Override
    public Builder description(String description) {
        this.description = description;
        return this;
    }

    @Override
    public Book buildBook() {
        return new Book(title, author, genre, available, year, pages, "Print", isbn, description);
    }


}

