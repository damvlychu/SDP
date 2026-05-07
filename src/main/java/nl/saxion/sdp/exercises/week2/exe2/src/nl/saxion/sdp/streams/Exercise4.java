package nl.saxion.sdp.exercises.week2.exe2.src.nl.saxion.sdp.streams;

import java.util.Arrays;
import java.util.List;

public class Exercise4 {
    public static void main(String[] args) {
        new Exercise4().exec();
    }

    public void exec() {
        List<String> list = Arrays.asList("this", "is", "a", "test");
        exercise(list);
    }

    public static double exercise(List<String> list) {
        //TODO Count all words with an even number of letters

        return list.stream().filter(t -> t.length() % 2 == 0).count();
    }
}