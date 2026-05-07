package nl.saxion.sdp.exercises.week2.exe2.src.nl.saxion.sdp.streams;

import java.util.Arrays;
import java.util.List;

public class Exercise5 {
    public static void main(String[] args) {
        new Exercise5().exec();
    }

    public void exec() {
        List<String> list = Arrays.asList("this", "is", "a", "test");
        exercise(list);
    }

    public static double exercise(List<String> list) {
        //TODO What is the average number of letters used in the words
        //     Hint: use .mapToInt or .collect

        return list.stream().mapToInt(String::length).average().orElse(0);
    }
}