package library;

import commands.*;
import exceptions.UserNotFoundException;
import library.Book.*;
import users.User;
import users.UserFactory;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class LibraryFacade {
    private final LibraryManager libraryManager = LibraryManager.getInstance();
    private final Scanner scanner;
    private User currentUser;
    private final Map<Integer, Command> adminCommands = new HashMap<>();
    private final Map<Integer, Command> userCommands = new HashMap<>();

    public LibraryFacade(Scanner scanner) {
        this.scanner = scanner;
        Users();
    }

    private void Users() {
        List<User> userList = new ArrayList<>(
                Arrays.asList(
                        UserFactory.createUser("kate", "Katerina", "Khomenko", "123",
                                "homenko123", "464646", "admin"),
                        UserFactory.createUser("zakhar", "Zakhar", "Grutsai", "147",
                                "mdslk", "655661651", "ordinary")
                ));
        libraryManager.setUserList(userList);
        libraryManager.setPrintBookList(generatePrintBookList());
        libraryManager.setElectronicBookList(generateElectronicBookList());
    }

    public void start() {
        while (true) {
            System.out.println("Welcome to Library");
            System.out.println("-------------------------");
            System.out.println("1. Log in");
            System.out.println("2. Sign up (Registration)");
            System.out.println("3. Exit");
            System.out.println("-------------------------\nchoice: ");

            int choice = UserChoice();

            switch (choice) {
                case 1:
                    logIn();
                    break;
                case 2:
                    signUp();
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Wrong choice. Please select 1, 2, or 3.");
            }
        }
    }

    private int UserChoice() {
        return Utils.getUserChoice(scanner);
    }

    private void logIn() {
        System.out.println("\n--- Log In ---");

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        User foundUser;
        try {
            foundUser = findUser(username, password);
        } catch (UserNotFoundException e) {
            System.out.println("Login failed. " + e.getMessage());
            return;
        }

        this.currentUser = foundUser;

        if (currentUser instanceof ActionWithBook) {
            initializeCommands((ActionWithBook) currentUser);
        }

        System.out.println("Found user: " + currentUser.getUsername() + ". Logging in...");

        if (currentUser.getRole().equals("admin")) {
            showAdminMenu();
        } else {
            showUserMenu();
        }
    }

    private void initializeCommands(ActionWithBook userActions) {
        adminCommands.clear();
        userCommands.clear();

        adminCommands.put(1, new ShowPrintBooksCommand(userActions, libraryManager, scanner));
        adminCommands.put(2, new ShowElectronicBooksCommand(libraryManager));
        adminCommands.put(3, new AddPrintBookCommand(userActions, scanner));
        adminCommands.put(4, new AddElectronicBookCommand(userActions, scanner));
        adminCommands.put(5, new DeletePrintBookCommand(userActions, scanner));
        adminCommands.put(6, new DeleteElectronicBookCommand(userActions, scanner));
        adminCommands.put(7, new UpdateBookCommand(userActions, libraryManager, scanner));
        adminCommands.put(8, new ViewFinesCommand(libraryManager));

        userCommands.put(1, new ShowPrintBooksCommand(userActions, libraryManager, scanner));
        userCommands.put(2, new ShowElectronicBooksCommand(libraryManager));
        userCommands.put(3, new DownloadEBookCommand(libraryManager, scanner));
        userCommands.put(4, new ViewMyFinesCommand(currentUser));
        userCommands.put(5, new BorrowBookCommand(libraryManager, currentUser, scanner));
        userCommands.put(6, new ReturnBookCommand(libraryManager, currentUser, scanner));
    }

    private void signUp() {
        System.out.println("\n--- Sign Up (Registration) ---");
        System.out.print("Enter username (required): ");
        String username = scanner.nextLine();
        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();
        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter phone number: ");
        String phoneNumber = scanner.nextLine();
        System.out.print("Enter role (admin/ordinary): ");
        String role = scanner.nextLine();
        if (role.isEmpty() || (!role.equals("admin") && !role.equals("ordinary"))) {
            role = "ordinary";
        }

        User newUser = UserFactory.createUser(username, firstName, lastName, password, email, phoneNumber, role);
        libraryManager.getUserList().add(newUser);

        System.out.println("\nRegistration successful! Welcome, " + firstName + ".");
        System.out.println("You can now log in.");
    }

    public User findUser(String userName, String password) throws UserNotFoundException {
        for (User user : libraryManager.getUserList()) {
            if (user.getUsername().equals(userName) && user.getPassword().equals(password)) {
                return user;
            }
        }
        throw new UserNotFoundException("Invalid username or password.");
    }

    private void showAdminMenu() {
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Show list of print books");
            System.out.println("2. Show list of e-books");
            System.out.println("3. Add a new print book");
            System.out.println("4. Add a new e-book");
            System.out.println("5. Delete a print book");
            System.out.println("6. Delete an e-book");
            System.out.println("7. Update a book");
            System.out.println("8. View Fines");
            System.out.println("9. Log out");
            System.out.print("choice: ");

            int choice = UserChoice();

            if (choice == 9) {
                System.out.println("Logging out...");
                this.currentUser = null;
                return;
            }
            Command command = adminCommands.get(choice);
            if (command != null) {
                command.execute();
            } else {
                System.out.println("Wrong choice.");
            }
        }
    }

    private void showUserMenu() {
        while (true) {
            System.out.println("\n--- User Menu ---");
            System.out.println("1. Show list of print books");
            System.out.println("2. Show list of Ebooks");
            System.out.println("3. Download E-book");
            System.out.println("4. View My Fines");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. Log out");
            System.out.println("------------------------");
            System.out.print("choice: ");

            int choice = UserChoice();
            if (choice == 7) {
                System.out.println("Logging out...");
                this.currentUser = null;
                return;
            }

            Command command = userCommands.get(choice);
            if (command != null) {
                command.execute();
            } else {
                System.out.println("Wrong choice.");
            }
        }
    }

    private List<Book> generatePrintBookList() {
        Director director = new Director();
        List<Book> books = new ArrayList<>();
        books.add(director.createPrintBook(new PrintBookBuilder(), "Harry Potter and the Philosopher's Stone", "J. K. Rowling", 1997, "Fantasy", 320, "978-966-7047-44-5", "The first part of the adventures of the young wizard."));
        books.add(director.createPrintBook(new PrintBookBuilder(), "The A.B.C. Murders", "Agatha Christie", 1869, "Classic Literature", 1225, "978-617-12-1234-5", "The solution to the murder"));
        books.add(director.createPrintBook(new PrintBookBuilder(), "1984", "George Orwell", 1949, "Dystopia", 328, "978-617-12-5678-9", "A classic novel about a totalitarian society."));
        return books;
    }

    private List<Book> generateElectronicBookList() {
        Director director = new Director();
        List<Book> books = new ArrayList<>();
        books.add(director.createElectronicBook(new ElectronicBookBuilder(), "Dune", "Frank Herbert", 1965, "Science Fiction", 704, "978-617-12-7777-7", "An epic novel about politics, ecology and prophetic visions.", "EPUB", 3.5, "https://example.com/dune.epub", true, 5, 0));
        books.add(director.createElectronicBook(new ElectronicBookBuilder(), "The Shadow of the Wind", "Carlos Ruiz Zafón", 2001, "Mystery", 544, "978-617-12-8888-8", "Barcelona in the 1940s: a boy discovers a mysterious book and gets into a whirlwind of intrigue.", "PDF", 2.1, "https://example.com/shadow.pdf", false, 10, 2));
        return books;
    }
}
