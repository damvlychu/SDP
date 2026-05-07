package nl.saxion.sdp.exercises.week2.exe2.src.nl.saxion.sdp.streams;

import java.util.ArrayList;
import java.util.Arrays;

public class Exercise6 {
    public static void main(String[] args) {
        if (countLetters("Hello World") != 10) {
            throw new RuntimeException("Function not correctly implemented");
        }
    }

    public static int countLetters(String input) {
        //todo: Implement the functionality using streams.
        return Arrays.stream(input.split("")).filter(t -> !t.equals(" ")).mapToInt(String::length).sum();
    }
}