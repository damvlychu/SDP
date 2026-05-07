package nl.saxion.sdp.exercises.week2.exe5;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;

public class Restaurant {
    public static void main(String[] args) {

        ArrayList<Item> menuItems = new ArrayList<>();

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
                    break;

                case 2:
                    System.out.println("Option 2 selected");
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid option");
            }
        }
    }
    public static ArrayList<Item> csvReader(String fileName) throws FileNotFoundException {
        ArrayList<Item> result = new ArrayList<>();
        Scanner scanner = new Scanner(new File(fileName));

        scanner.nextLine();
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] fields = line.split(",");
            if (fields[0].equalsIgnoreCase("d")) {
                Item item = new Drink(fields[1],Double.parseDouble(fields[2]),Integer.parseInt(fields[3]),Boolean.parseBoolean(fields[4]));
                result.add(item);
            }
            else if (fields[0].equalsIgnoreCase("f")) {
                Item item = new Food(fields[1],Double.parseDouble(fields[2]),Integer.parseInt(fields[3]),Boolean.parseBoolean(fields[4]));
                result.add(item);
            }
        }
        return result;
    }
    public static void showMenu(ArrayList<Item> menuItems) {
        menuItems.forEach(System.out::println);
    }
    public static void showInput(){
        System.out.println("1. Show menu and place order:");
        System.out.println("2. Show entire order:");
        System.out.println("0. Exit");
    }
}

