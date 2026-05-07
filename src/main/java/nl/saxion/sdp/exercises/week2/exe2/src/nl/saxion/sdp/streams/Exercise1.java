package nl.saxion.sdp.exercises.week2.exe2.src.nl.saxion.sdp.streams;

import java.util.Arrays;
import java.util.List;

public class Exercise1 {
    public static void main(String[] args) {
        new Exercise1().exec();
    }

    public void exec() {
        List<String> list = Arrays.asList("this", "is", "a", "test");
        exercise(list);
    }

    private int exercise(List<String> list) {
        //TODO Count the number of letters for all strings starting with a "t"
        //     using a 'normal' for loop
        //TODO code here
        return list.stream().filter(t -> t.startsWith("t")).mapToInt(String::length).sum();

    }
}