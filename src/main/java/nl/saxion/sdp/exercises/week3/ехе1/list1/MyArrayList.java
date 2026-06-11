package nl.saxion.sdp.exercises.list1;

public class MyArrayList implements MyList {
    public static final int DEFAULT_INIT_SIZE = 11;
    private String[] elements;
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
        String[] original = elements;
        elements = new String[size];
        if (original!=null) {
            System.arraycopy(original, 0, elements, 0, size);
        }
    }

    @Override
    public boolean add(String element) {
        return false;
    }

    @Override
    public void add(int index, String element) {

    }

    @Override
    public void clear() {

    }

    @Override
    public boolean contains(String element) {
        return false;
    }

    @Override
    public String get(int index) {
        return null;
    }

    @Override
    public int indexOf(String element) {
        return 0;
    }

    @Override
    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override
    public String remove(int index) {
        return null;
    }

    @Override
    public boolean remove(String element) {
        return false;
    }

    @Override
    public String set(int index, String element) {
        return null;
    }

    @Override
    public int getSize() {
        return this.size;
    }
}
