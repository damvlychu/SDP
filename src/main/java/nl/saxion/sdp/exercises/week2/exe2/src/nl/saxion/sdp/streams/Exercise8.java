package nl.saxion.sdp.exercises.week2.exe2.src.nl.saxion.sdp.streams;

import java.util.Arrays;

public class Exercise8 {
    /** helper function to compare doubles **/
    public static boolean areEqual(double a, double b, double epsilon) {
        return Math.abs(a - b) < epsilon;
    }

    public static void main(String[] args) {
        double avg = calculateAverageWordLength("Hello world, this is a test string.");
        if (!areEqual(avg,4.143d, 0.001)) {
            throw new RuntimeException("Function not correctly implemented");
        }
        System.out.println("Function correctly implemented");
    }

    public static double calculateAverageWordLength(String input) {
        //todo: your implementation here
        return Arrays.stream(input.split(" ")).mapToDouble(String::length).average().getAsDouble();
    }
}

