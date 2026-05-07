package nl.saxion.sdp.exercises.week2.exe3;

import nl.saxion.sdp.utils.Person;

import java.util.Arrays;
import java.util.List;

public class Step1 {

    public static void main(String[] args) {
        List<Person> values = Arrays.asList(new Person("Tom"), new Person("Jack"), new Person("Jill"));

        // TODO: Print each person using "forEach" and the customPrint method.
        values.stream().forEach(Step1::customPrint);
    }

    public static void customPrint(Person p){
        System.out.println(p.getName());
    }
}
