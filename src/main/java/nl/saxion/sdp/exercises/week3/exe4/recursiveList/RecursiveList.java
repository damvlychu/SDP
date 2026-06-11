package nl.saxion.sdp.exercises.week3.exe4.recursiveList;

public interface RecursiveList<T> {

    void add(T value);

    boolean remove(T value);

    boolean contains(T value);

    int getCount();

    boolean isEmpty();

    void clear();
}
