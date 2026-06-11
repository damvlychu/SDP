package nl.saxion.sdp.exercises.list2;

public class MyArrayList<T> implements MyList<T> {
    public static final int DEFAULT_INIT_SIZE = 11;
    private T[] elements;
    private int size;

    public MyArrayList() {
        this(DEFAULT_INIT_SIZE);
    }

    public MyArrayList(int initialSize) {
        if (initialSize<1) {
            throw new IllegalArgumentException("Initial size must be a positive number.");
        }
        this.size = 0;
        growArray(initialSize);
    }

    /**
     * Create a new bigger array and copy the previous elements.
     * @param size capactity of the new list.
     */
    private void growArray(int size) {
        if (elements!=null && size<elements.length) {
            throw new IllegalArgumentException("Cannot grow to shorter array.");
        }
        T[] original = elements;
        //noinspection unchecked
        elements = (T[])new Object[size];
        if (original!=null) {
            System.arraycopy(original, 0, elements, 0, size);
        }
    }

    @Override
    public boolean add(T element) {
        return false;
    }

    @Override
    public void add(int index, T element) {

    }

    @Override
    public void clear() {

    }

    @Override
    public boolean contains(T element) {
        return false;
    }

    @Override
    public T get(int index) {
        return null;
    }

    @Override
    public int indexOf(T element) {
        return 0;
    }

    @Override
    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override
    public T remove(int index) {
        return null;
    }

    @Override
    public boolean remove(T element) {
        return false;
    }

    @Override
    public T set(int index, T element) {
        return null;
    }

    @Override
    public int getSize() {
        return this.size;
    }
}
