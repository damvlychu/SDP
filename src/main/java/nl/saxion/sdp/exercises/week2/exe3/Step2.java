package nl.saxion.sdp.exercises.week2.exe3;

import nl.saxion.sdp.utils.MyCustomPrinter;
import nl.saxion.sdp.utils.Person;

import java.util.Arrays;
import java.util.List;

public class Step2 {
    public static void main(String[] args) {
        List<Person> values = Arrays.asList(new Person("Tom"), new Person("Piet"), new Person("Henk"));

        MyCustomPrinter somePrinter = new MyCustomPrinter();

        // TODO: Print each person using "forEach" and somePrinter.
        values.stream().forEach(somePrinter::doPrint);
    }
}
