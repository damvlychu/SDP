package nl.saxion.sdp.exercises.week2.exe2.src.nl.saxion.sdp.streams;

import java.util.Arrays;

public class Exercise7 {
    public static void main(String[] args) {
        String[] expectation = {"this","test"};
        if (!Arrays.deepEquals(getWordsStartingWith('t', "this is a test"),expectation)) {
            throw new RuntimeException("Function not correctly implemented");
        }
    }

    public static String[] getWordsStartingWith(char letter, String input) {

        String let = String.valueOf(letter);

        return Arrays.stream(input.split("\\s+"))
                .filter(word -> word.startsWith(let))
                .toArray(String[]::new);
    }
}