package commands;


import library.Book.ActionWithBook;

import java.util.Scanner;

public class DeletePrintBookCommand implements Command {
    private ActionWithBook userActions;
    private Scanner scanner;

    public DeletePrintBookCommand(ActionWithBook userActions, Scanner scanner) {
        this.userActions = userActions;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        userActions.deleteBook(scanner);
    }
}
