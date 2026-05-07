package nl.saxion.sdp.exercises.week2.exe5;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Restaurant {

    public static ArrayList<Item> menuItems = new ArrayList<>();
    public static ArrayList<Item> order = new ArrayList<>();

    public static void main(String[] args) {

        try {
            menuItems = csvReader("src/main/java/nl/saxion/sdp/csv/menu.csv");
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {

            showInput();
            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    showMenu(menuItems);
                    System.out.println("Choose item number:");
                    int menuChoice = scanner.nextInt();
                    placeOrder(menuChoice);
                    break;

                case 2:
                    System.out.println("Your order:");
                    showMenu(order);
                    break;
                case 3:
                    System.out.println("Your order total is:");
                    System.out.println(calculateTotalSum(order));
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid option");
            }
        }

        scanner.close();
    }

    public static ArrayList<Item> csvReader(String fileName) throws FileNotFoundException {

        ArrayList<Item> result = new ArrayList<>();
        Scanner scanner = new Scanner(new File(fileName));

        scanner.nextLine();

        while (scanner.hasNextLine()) {
            String[] fields = scanner.nextLine().split(",");

            if (fields[0].equalsIgnoreCase("d")) {
                result.add(new Drink(
                        fields[1],
                        Double.parseDouble(fields[2]),
                        Integer.parseInt(fields[3]),
                        Boolean.parseBoolean(fields[4])
                ));
            } else if (fields[0].equalsIgnoreCase("f")) {
                result.add(new Food(
                        fields[1],
                        Double.parseDouble(fields[2]),
                        Integer.parseInt(fields[3]),
                        Boolean.parseBoolean(fields[4])
                ));
            }
        }

        return result;
    }
    public static void checkForAlcohol(ArrayList<Item> items) {

    }
    public static double calculateTotalSum(ArrayList<Item> items) {
        return items.stream().mapToDouble(Item::getPrice).sum();
    }

    public static void showMenu(ArrayList<Item> items) {
        for (int i = 0; i < items.size(); i++) {
            System.out.println(i + ". " + items.get(i));
        }
    }

    public static void placeOrder(int userInput) {

        if (userInput >= 0 && userInput < menuItems.size()) {
            order.add(menuItems.get(userInput));
            System.out.println("Added to order: " + menuItems.get(userInput));
        } else {
            System.out.println("Invalid item number");
        }
    }

    public static void showInput() {
        System.out.println("\nMenu:");
        System.out.println("1. Show menu and place order");
        System.out.println("2. Show entire order");
        System.out.println("3. Show bill total:");
        System.out.println("0. Exit");
    }
}