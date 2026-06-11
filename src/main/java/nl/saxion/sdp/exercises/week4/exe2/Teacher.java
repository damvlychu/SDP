package nl.saxion.sdp.exercises.week4.exe1;

import java.io.Serializable;

public class Teacher extends Person {
    private String code;
    private String title;

    public Teacher(String firstName, String lastName, String intials, String code, String title) {
        super(firstName, lastName, intials);
        this.code = code;
        this.title = title;
    }


    @Override
    public String toString() {
        return super.toString() + " Teacher code: " + code + ", title: " + title;
    }
}
