package library.Book;


public class Director {


    public Book createPrintBook(
            Builder builder,
            String title,
            String author,
            int year,
            String genre,
            int pages,
            String isbn,
            String description
    ) {
        builder.setTitle(title);
        builder.setAuthor(author);
        builder.setYear(year);
        builder.setGenre(genre);
        builder.setPages(pages);
        builder.setISBN(isbn);
        builder.description(description);
        return builder.buildBook();
    }

    public Book createElectronicBook(
            Builder builder,
            String title,
            String author,
            int year,
            String genre,
            int pages,
            String isbn,
            String description,
            String fileFormat,
            double fileSizeMB,
            String downloadLink,
            boolean isDRMProtected,
            int maxDownloads,
            int currentDownloads
    ) {
        builder.setTitle(title);
        builder.setAuthor(author);
        builder.setYear(year);
        builder.setGenre(genre);
        builder.setPages(pages);
        builder.setISBN(isbn);
        builder.description(description);
        builder.fileFormat(fileFormat);
        builder.fileSizeMB(fileSizeMB);
        builder.downloadLink(downloadLink);
        builder.drmProtected(isDRMProtected);
        builder.maxDownloads(maxDownloads);
        builder.currentDownloads(currentDownloads);
        return builder.buildBook();
    }
}
