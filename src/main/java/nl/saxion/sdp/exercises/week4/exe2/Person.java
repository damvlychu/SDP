package nl.saxion.sdp.exercises.week4.exe1;

import java.io.Serializable;

public class Person implements Serializable {
    private String firstName;
    private String lastName;
    private String intials;

    public Person(String firstName, String lastName, String intials) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.intials = intials;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " " + intials;
    }
}
