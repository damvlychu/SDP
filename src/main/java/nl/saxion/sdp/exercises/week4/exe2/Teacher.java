package nl.saxion.sdp.exercises.week4.exe2;

import java.io.Serializable;

public class Teacher extends Person implements Serializable {
    private String code;
    private String title;

    public Teacher(String firstName, String lastName, String intials, String code, String title) {
        super(firstName, lastName, intials);
        this.code = code;
        this.title = title;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return super.toString() + " Teacher code: " + code + ", title: " + title;
    }
}
