package commands;

import users.User;

public class ViewMyFinesCommand implements Command {
    private User currentUser;

    public ViewMyFinesCommand(User currentUser) {
        this.currentUser = currentUser;
    }

    @Override
    public void execute() {
        System.out.println("\n--- My Fines ---");
        System.out.println("Your current fine is: " + currentUser.getFine());
    }
}
