package library.Book;

/**
 * Builder для електронних книг.
 */
public class ElectronicBookBuilder implements Builder {
    private String title;
    private String author;
    private String genre;
    private boolean available = true;
    private int year;
    private int pages;
    private String isbn;
    private String description;
    private String fileFormat;
    private double fileSizeMB;
    private String downloadLink;
    private boolean drmProtected;
    private int maxDownloads;
    private int currentDownloads;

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
    public void fileFormat(String fileFormat) {
        this.fileFormat = fileFormat;
    }

    @Override
    public void fileSizeMB(double fileSizeMB) {
        this.fileSizeMB = fileSizeMB;
    }

    @Override
    public void downloadLink(String downloadLink) {
        this.downloadLink = downloadLink;
    }

    @Override
    public void drmProtected(boolean isDRMProtected) {
        this.drmProtected = isDRMProtected;
    }

    @Override
    public void maxDownloads(int maxDownloads) {
        this.maxDownloads = maxDownloads;
    }

    @Override
    public void currentDownloads(int currentDownloads) {
        this.currentDownloads = currentDownloads;
    }

    @Override
    public Book buildBook() {
        return new Book(
                title,
                author,
                genre,
                available,
                year,
                pages,
                "Electronic",
                isbn,
                description,
                fileFormat,
                fileSizeMB,
                downloadLink,
                drmProtected,
                maxDownloads,
                currentDownloads
        );
    }
}

