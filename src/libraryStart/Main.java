package libraryStart;

import library.LibraryFacade;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LibraryFacade libraryFacade = new LibraryFacade(scanner);
        libraryFacade.start();
    }
}
