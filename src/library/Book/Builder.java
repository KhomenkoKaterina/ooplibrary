package library.Book;

public interface Builder {



    void setTitle(String title);

    void setAuthor(String author);

    void setYear(int year);

    void setGenre(String genre);

    void setPages(int pages);

    void setISBN(String isbn);

    Builder title(String title);

    Builder author(String author);

    Builder year(int year);

    Builder pages(int pages);


    Builder description(String description);

    Book buildBook();

    default void fileFormat(String fileFormat) { }
    default void fileSizeMB(double fileSizeMB) { }
    default void downloadLink(String downloadLink) { }
    default void drmProtected(boolean isDRMProtected) { }
    default void maxDownloads(int maxDownloads) { }
    default void currentDownloads(int currentDownloads) { }

}


