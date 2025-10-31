package org.otabek.controller;

import org.otabek.dao.parameters.Parameter;
import org.otabek.dao.parameters.cup.CategoryParam;
import org.otabek.dao.parameters.plate.RadiusParam;
import org.otabek.dao.parameters.tablewares.*;
import org.otabek.dao.parameters.teapot.StyleParam;
import org.otabek.view.SearchView;
import org.otabek.view.TablewareView;

import java.util.Scanner;

public class MainController {
    private static final ItemProvider provider = new ItemProvider();
    protected static boolean isWorking = true;

    public static boolean isWorking() {
        return isWorking;
    }

    public void setIsWorking(boolean isWorking) {
        MainController.isWorking = isWorking;
    }

    public void checkCommand(String command) {
        switch (command) {
            case "/products" -> TablewareView.printer(provider.findAll());
            case "/search" -> new SearchView().printSearchMenu();
            case "/exit" -> setIsWorking(false);
            default -> System.out.println("Incorrect command!");
        }
    }

    public void checkSearchCommand(String command) {
        Scanner scanner = new Scanner(System.in);
        String type;
        switch (command) {
            case "/id" -> {
                System.out.println("Enter id: ");
                type = "int";
                String value = scanner.nextLine();
                if (checkType(value, type)) {
                    Parameter parameter = new IdParam(Integer.parseInt(value));
                    TablewareView.printer(provider.find(parameter));
                } else {
                    System.out.println("Invalid value to convert. Please, enter correct form.");
                }
            }
            case "/name" -> {
                System.out.println("Enter name: ");
                String value = scanner.nextLine();
                Parameter parameter = new NameParam(value);
                TablewareView.printer(provider.find(parameter));
            }
            case "/width" -> {
                System.out.println("Enter width: ");
                type = "float";
                String value = scanner.nextLine();
                if (checkType(value, type)) {
                    Parameter parameter = new WidthParam(Float.parseFloat(value));
                    TablewareView.printer(provider.find(parameter));
                } else {
                    System.out.println("Invalid value to convert. Please, enter correct form.");
                }
            }
            case "/color" -> {
                System.out.println("Enter color: ");
                String value = scanner.nextLine();
                Parameter parameter = new ColorParam(value);
                TablewareView.printer(provider.find(parameter));
            }
            case "/price" -> {
                System.out.println("Enter price: ");
                String value = scanner.nextLine();
                type = "float";
                if (checkType(value, type)) {
                    Parameter parameter = new PriceParam(Float.parseFloat(value));
                    TablewareView.printer(provider.find(parameter));
                } else {
                    System.out.println("Invalid value to convert. Please, enter correct form.");
                }
            }
            case "/radius" -> {
                System.out.println("Enter radius: ");
                String value = scanner.nextLine();
                type = "float";
                if (checkType(value, type)) {
                    Parameter parameter = new RadiusParam(Float.parseFloat(value));
                    TablewareView.printer(provider.findRadius(parameter));
                } else {
                    System.out.println("Invalid value to convert. Please, enter correct form.");
                }
            }
            case "/category" -> {
                System.out.println("Enter category: ");
                String value = scanner.nextLine();
                Parameter parameter = new CategoryParam(value);
                TablewareView.printer(provider.findCategory(parameter));
            }
            case "/style" -> {
                System.out.println("Enter style: ");
                String value = scanner.nextLine();
                Parameter parameter = new StyleParam(value);
                TablewareView.printer(provider.findStyle(parameter));
            }
            case "/exit" -> System.out.println("Exit from search menu.");
            default -> System.out.println("Invalid command. Please, try again next time!!");
        }
    }

    private boolean checkType(String value, String type) {
        try {
            switch (type) {
                case "string" -> {
                    return true;
                }
                case "int" -> {
                    try {
                        Integer.parseInt(value);
                        return true;
                    } catch (NumberFormatException e) {
                        return false;
                    }
                }
                case "float" -> {
                    try {
                        Float.parseFloat(value);
                        return true;
                    } catch (NumberFormatException e) {
                        return false;
                    }
                }
                default -> {
                    return false;
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Error while converting the value. Please, enter correct type!");
            return false;
        }
    }
}
