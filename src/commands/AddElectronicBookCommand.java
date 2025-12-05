package commands;


import library.Book.ActionWithBook;

import java.util.Scanner;

public class AddElectronicBookCommand implements Command {
    private ActionWithBook userActions;
    private Scanner scanner;

    public AddElectronicBookCommand(ActionWithBook userActions, Scanner scanner) {
        this.userActions = userActions;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        userActions.addElectronicBook(scanner);
    }
}
