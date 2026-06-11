package nl.saxion.sdp.exercises.week4.exe1;

import nl.saxion.sdp.exercises.week4.exe2.Person;

public class Student extends Person {
    private int studentNr;

    public Student(String firstName, String lastName, String intials, int studentNr) {
        super(firstName, lastName, intials);
        this.studentNr = studentNr;
    }


    @Override
    public String toString() {
        return super.toString() + " studentNr:" + studentNr;
    }

}
