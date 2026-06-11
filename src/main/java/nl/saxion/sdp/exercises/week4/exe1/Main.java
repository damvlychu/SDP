package nl.saxion.sdp.exercises.week4.exe1;

import nl.saxion.sdp.exercises.week4.exe2.Person;
import nl.saxion.sdp.exercises.week4.exe2.Teacher;

import java.io.*;
import java.util.ArrayList;

public class Main {
    static void main(String[] args) throws IOException, ClassNotFoundException {
        Student s = new Student("Mark", "M.", "Hamill", 12345);
        Teacher t = new Teacher("Frederik", "F.", "Bonte", "fbo11", "ing.");
        ArrayList<Person> people = new ArrayList<>();
        people.add(t);
        people.add(s);
        readFile();
    }
    public static void writeArray(ArrayList<Person> people) throws IOException {
        String filename = "resources/arrayOfObjects.obj";
        FileOutputStream fos = new FileOutputStream(filename);
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(people);
        oos.close();
    }
    public static void writeFile(Person s, Person t) throws IOException, ClassNotFoundException {


// Create an Object Output Stream.
        String filename = "resources/objects.txt";
        FileOutputStream fos = new FileOutputStream(filename);
        ObjectOutputStream oos = new ObjectOutputStream(fos);

// Write some data...
        oos.writeObject(t);
        oos.writeObject(s);

// Close the stream (and the containing file).
        oos.close();
    }
    public static void readFile() throws IOException, ClassNotFoundException {
        String filename = "resources/arrayOfObjects.obj";
        FileInputStream fis = new FileInputStream(filename);
        ObjectInputStream ois = new ObjectInputStream(fis);

// Read objects in the SAME order.
        //Teacher other_t = (Teacher)ois.readObject();
        //Student other_s = (Student)ois.readObject();
        ArrayList<Person> people = (ArrayList<Person>) ois.readObject();
// Close the stream (and the containing file).
        ois.close();

// Show that reading succeeded.
        for( Person p : people ) {
            System.out.println(p);
        }
    }
}