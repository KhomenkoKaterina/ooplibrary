package commands;


import library.Book.ActionWithBook;

import java.util.Scanner;

public class AddPrintBookCommand implements Command {
    private ActionWithBook userActions;
    private Scanner scanner;

    public AddPrintBookCommand(ActionWithBook userActions, Scanner scanner) {
        this.userActions = userActions;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        userActions.addNewBook(scanner);
    }
}
