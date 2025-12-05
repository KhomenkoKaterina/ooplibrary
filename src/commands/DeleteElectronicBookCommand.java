package commands;


import library.Book.ActionWithBook;

import java.util.Scanner;

public class DeleteElectronicBookCommand implements Command {
    private ActionWithBook userActions;
    private Scanner scanner;

    public DeleteElectronicBookCommand(ActionWithBook userActions, Scanner scanner) {
        this.userActions = userActions;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        userActions.deleteElectronicBook(scanner);
    }
}
