package nl.saxion.sdp.exercises.week2.exe1;

public class main {
    public static void main(String[] args) {

        Log log = ((message, level) -> System.out.println(level + ". " + message));

        log.log("Hello World!", 1);
        log.log("Hello World!", 2);
        log.log("Hello World!", 3);
    }
}