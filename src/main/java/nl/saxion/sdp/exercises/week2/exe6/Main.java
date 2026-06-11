package nl.saxion.sdp.exercises.week2.exe6;

import java.util.Scanner;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int choice = input.nextInt();
    Inventory inventory = new Inventory();
    Product product1 = new Product("bmw001", "BMW M5", 55000,5);
    Product product2 = new Product("bmw002", "BMW M1", 25000,2);
    Product product3 = new Product("bmw003", "BMW M3", 55000,10);
        inventory.addProduct(product1);
        inventory.addProduct(product2);
        inventory.addProduct(product3);
    while (choice != 0) {
        printMenu();
            switch (choice) {
                case 1:
                    Product p = addProductType();
                    inventory.addProduct(p);
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 0:
                    System.out.println("Exiting...");

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
    public static void removeProductType(Product product) {}
    public static Product addProductType(){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter product id: ");
        String productId = input.next();
        System.out.println("Enter product name: ");
        String name = input.next();
        System.out.println("Enter product price: ");
        int price = input.nextInt();
        System.out.println("Enter product quantity: ");
        int quantity = input.nextInt();
        return new Product(productId, name, price, quantity);
    }
    public static void printMenu(){
        System.out.println("1. Add a product to the inventory");
        System.out.println("2. Remove a product from the inventory");
        System.out.println("3. Update the stock of a product in the inventory");
        System.out.println("4. Get the total value of the inventory");
        System.out.println("5. Count the total number of items in the inventory");
        System.out.println("0. Exit");
    }
}
