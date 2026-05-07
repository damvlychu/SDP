package nl.saxion.sdp.exercises.week2.exe4;

import java.io.File;
import java.io.FileNotFoundException;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Collectors;

public class IndianDishes {

    public static void main() {
        ArrayList<Food> foods = new ArrayList<>();
        try {
            foods = csvReader("src/main/java/nl/saxion/sdp/exercises/week2/exe4/indian_food.csv");
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        //foods.forEach(System.out::println);
        //veganDishesList(foods).stream().forEach(t -> System.out.println(t.toString()));
        //getDesserts(foods).stream().forEach(food -> System.out.println(food.toString()));
        //getSpecIngredients(foods, "oil").stream().forEach(food -> System.out.println(food));
        //convertDishesToNamesOnly(foods);
        //convertDishesToNamesOnly(foods).stream().forEach(System.out::println);
        //getListOfUniqueIngredients(foods);
    }

    //TODO: conver list of dishes to list of unique ingredients
    public static void getListOfUniqueIngredients(ArrayList<Food> foods) {
        foods.stream().map(f -> f.getIngridients().split(",")).flatMap(Arrays::stream).map(String::trim).distinct().forEach(System.out::println);
    }
    //TODO: convert list of dishes to list of names
    public static ArrayList convertDishesToNamesOnly(ArrayList<Food> foods) {

        return foods.stream()
                .map(Food::getName)
                .collect(Collectors.toCollection(ArrayList::new));

    }
    //TODO: get specific ingredient
    public static ArrayList getSpecIngredients(ArrayList<Food> foods, String ingredient) {
        return foods.stream().filter(t -> t.getIngridients().contains(ingredient)).collect(Collectors.toCollection(ArrayList::new));
    }
    //TODO: get vegan dishes
    public static ArrayList veganDishesList(ArrayList<Food> dishes) {
        return dishes.stream().filter(t -> t.getDiet().equals("vegetarian")).collect(Collectors.toCollection(ArrayList::new));
    }
    //TODO: get desserts
    public static ArrayList getDesserts(ArrayList<Food> dishes) {
        return dishes.stream().filter(t -> t.getCourse().equals("dessert")).collect(Collectors.toCollection(ArrayList::new));
    }


    public static ArrayList csvReader(String fileName) throws FileNotFoundException {
        ArrayList<Food> foods = new ArrayList<>();
        Scanner sc = new Scanner(new File(fileName));
        sc.nextLine();
        while (sc.hasNextLine()) {

            String[] line = sc.nextLine().split(";");
            Food food = new Food(line[0], line[1], line[2], line[6]);
            foods.add(food);
        }
        return foods;
    }
}
