package nl.saxion.sdp.week1.carTest;

import java.util.Scanner;

public class CarDrivingSim {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("This is a car driving sim");

        System.out.print("Please enter the brand: ");
        String brand = in.nextLine();

        System.out.print("Please enter the license plate number: ");
        String licensePlateNumber = in.nextLine();

        System.out.print("Please enter the tank capacity: ");
        int tankCapacity = in.nextInt();

        System.out.print("Please enter the consumption (liters per 100km): ");
        int consumption = in.nextInt();

        Car car = new Car(brand, licensePlateNumber, tankCapacity, consumption);

        int menuInput;

        do {
            drawMenu();
            System.out.print("Choose an option: ");
            menuInput = in.nextInt();

            switch (menuInput) {
                case 1:
                    System.out.println(car); // calls toString()
                    break;

                case 2:
                    System.out.print("Please enter how many km you want to drive: ");
                    int km = in.nextInt();
                    car.drive(km);
                    break;

                case 3:
                    System.out.print("Enter how many liters to refuel: ");
                    int liters = in.nextInt();
                    car.fuel(liters);
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (menuInput != 0);

        in.close();
    }

    public static void drawMenu() {
        System.out.println("\n1. Display car stats");
        System.out.println("2. Drive some km");
        System.out.println("3. Refuel");
        System.out.println("0. Exit");
    }
}
