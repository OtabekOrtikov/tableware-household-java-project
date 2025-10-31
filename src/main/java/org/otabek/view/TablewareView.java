package org.otabek.view;

import org.otabek.controller.MainController;
import org.otabek.entity.Tablewares;

import java.util.Collection;
import java.util.Scanner;

public class TablewareView {
    private static final MainController controller = new MainController();
    public static void app() {
        Scanner scanner = new Scanner(System.in);
        printWelcomeText();
        getAllCommands();
        String command = scanner.nextLine();
        controller.checkCommand(command);
    }

    public static void printer(Collection<Tablewares> tablewares) {
        if (tablewares.isEmpty()) {
            System.out.println("Unfortunately, collection is empty.");
        } else {
            for (Tablewares tableware : tablewares) {
                System.out.println(tableware);
            }
        }
    }

    private static void printWelcomeText() {
        System.out.println("\nHello, this is Tableware and household goods warehouse application!");
        System.out.println("Powered by Otabek Ortikov (Otabek_Ortikov@student.itpu.uz)");
        System.out.println("Start creating date: 03.03.2024");
        System.out.println("End creating date: 09.05.2024\n");
    }

    private static void getAllCommands() {



        System.out.println("""
                Command list:
                
                1. See all products - /products
                2. Search for item - /search
                3. Exit - /exit
                
                Enter the command:""");
    }

}
