package nl.saxion.sdp.exercises.week3.exe3.linkdedList;

/**
 * Simple List interface defining just a few of the operations available in the
 * {@link java.util.List} interface.
 * This version IS generic.
 */
public interface MyList<T> {

    /**
     * Appends the specified element to the end of this list
     *
     * @param element element to be appended to this list
     * @return {@code true}
     * @throws NullPointerException if the specified element is null
     */
    boolean add(T element);

    /**
     * Inserts the specified element at the specified position in this list
     *
     * @param index   index at which the specified element is to be inserted
     * @param element element to be inserted
     * @throws NullPointerException      if the specified element is null
     * @throws IndexOutOfBoundsException if the index is out of range
     *                                   ({@code index < 0 || index > size()})
     */
    void add(int index, T element);

    /**
     * Removes all elements from this list
     */
    void clear();

    /**
     * Returns true if this list contains the specified element
     */
    boolean contains(T element);

    /**
     * Returns the element at the specified position
     */
    T get(int index);

    /**
     * Returns index of element or -1 if not found
     */
    int indexOf(T element);

    /**
     * Returns true if list is empty
     */
    boolean isEmpty();

    /**
     * Removes element at index
     */
    T remove(int index);

    /**
     * Removes first occurrence of element
     */
    boolean remove(T element);

    /**
     * Replaces element at index
     */
    T set(int index, T element);

    /**
     * Returns number of elements in list
     */
    int getSize();
}
