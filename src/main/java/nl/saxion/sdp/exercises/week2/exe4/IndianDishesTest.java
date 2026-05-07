package nl.saxion.sdp.exercises.week2.exe4;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.Assert.assertEquals;


public class IndianDishesTest {

    @Test
    public void getDesserts_ShouldReturnOnlyDesserts() {

        ArrayList<Food> foods = new ArrayList<>();

        foods.add(new Food("Cake", "sugar", "vegetarian", "dessert"));
        foods.add(new Food("Soup", "water", "vegetarian", "main course"));

        ArrayList<Food> result = IndianDishes.getDesserts(foods);

        assertEquals(1, result.size());
        assertEquals("Cake", result.get(0).getName());
    }
    @Test
    public void getIngrids_ShouldReturnOnlyIngrids() {
        ArrayList<Food> foods = new ArrayList<>();
        foods.add(new Food("Cake", "sugar1, sugar2, sugar3, sugar4", "vegetarian", "main course"));

    }
}
