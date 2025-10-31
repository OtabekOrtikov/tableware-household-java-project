package org.otabek.view;

import org.otabek.controller.MainController;

import java.util.Scanner;

public class SearchView {
    private static final MainController controller = new MainController();

    public void printSearchMenu() {
        Scanner scanner = new Scanner(System.in);
        printSearchCommand();
        String searchCommand = scanner.nextLine();
        controller.checkSearchCommand(searchCommand);
    }

    private void printSearchCommand() {
        System.out.println("""
                Available types for searching:
                1. ID - /id
                2. Name - /name
                3. Width - /width
                4. Color - /color
                5. Price - /price
                6. Radius - /radius
                7. Category - /category
                8. Style - /style
                9. Exit - /exit
                
                Enter command:""");
    }
}
