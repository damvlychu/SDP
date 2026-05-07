package nl.saxion.sdp.exercises.week2.exe2.src.nl.saxion.sdp.streams;

import java.util.Arrays;

public class Exercise9 {
    public static void main(String[] args) {
        int[] wordLengths = countWordsStartingWith('h', "hello world this, I hope is a hello string");
        int[] expected = {5,4,5};
        if (!Arrays.equals(wordLengths,expected)) {
            throw new RuntimeException("Function not correctly implemented");
        }
        System.out.println("Function correctly implemented");
    }

    public static int[] countWordsStartingWith(char letter, String input) {
        //todo: your implementation here
        String l = letter + "";
        return Arrays.stream(input.split("\\s+")).filter(t -> t.startsWith(l)).filter(t -> !t.equals(" ")).mapToInt(String::length).toArray();
    }
}

