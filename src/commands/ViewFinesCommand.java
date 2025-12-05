package commands;

import library.LibraryManager;
import users.User;

public class ViewFinesCommand implements Command {
    private LibraryManager libraryManager;

    public ViewFinesCommand(LibraryManager libraryManager) {
        this.libraryManager = libraryManager;
    }

    @Override
    public void execute() {
        System.out.println("\n--- User Fines ---");
        for (User user : libraryManager.getUserList()) {
            System.out.println("User: " + user.getUsername() + ", Fine: " + user.getFine());
        }
    }
}
