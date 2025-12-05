package commands;

import library.LibraryManager;

public class ShowElectronicBooksCommand implements Command {
    private LibraryManager libraryManager;

    public ShowElectronicBooksCommand(LibraryManager libraryManager) {
        this.libraryManager = libraryManager;
    }

    @Override
    public void execute() {
        System.out.println("Showing list of eBooks...");
        int eBookNumber = 1;
        for (var book : libraryManager.getElectronicBookList()) {
            System.out.println("Book #" + eBookNumber++);
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("-------------------------");
        }
    }
}
