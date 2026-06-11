package nl.saxion.sdp.exercises.week4.exe2;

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

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setIntials(String intials) {
        this.intials = intials;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getIntials() {
        return intials;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " " + intials;
    }
}
