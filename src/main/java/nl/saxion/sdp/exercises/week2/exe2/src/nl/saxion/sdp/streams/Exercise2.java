package nl.saxion.sdp.exercises.week2.exe2.src.nl.saxion.sdp.streams;

import java.util.Arrays;
import java.util.List;

public class Exercise2 {
    public static void main(String[] args) {
        new Exercise2().exec();
    }

    public void exec() {
        List<String> list = Arrays.asList("this", "is", "a", "test");
        exercise(list);
    }

    public static int exercise(List<String> list) {
        //TODO Count the number of letters for all strings starting with a "t"
        //     using a stream (map followed by reduce).
        //     Do not use the method operator (::)

        return list.stream().filter(t -> t.startsWith("t")).map(t -> t.length()).reduce(0, (a, b) -> a + b);
    }
}