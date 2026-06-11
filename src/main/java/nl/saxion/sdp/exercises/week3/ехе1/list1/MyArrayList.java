package nl.saxion.sdp.exercises.week3.ехе1.list1;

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
            System.arraycopy(original, 0, elements, 0, this.size);
        }
    }

    @Override
    public boolean add(String element) {
        if (size==elements.length) {
            growArray(elements.length*2);
        }
        elements[size] = element;
        size++;
        return true;
    }

    @Override
    public void add(int index, String element) {
        if (index > size || index < 0) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        if (size >= elements.length) {
            growArray(elements.length * 2);
        }


        for (int i=size; i>index; i--) {
            elements[i]=elements[i-1];
        }
        elements[index]=element;
        size++;

    }

    @Override
    public void clear() {
        for (int i = 0; i < size; i++) {
            elements[i]=null;
        }
        size = 0;
    }

    @Override
    public boolean contains(String element) {
        for (int i = 0; i < size; i++) {
            if (elements[i].equals(element)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String get(int index) {
        if (index<0 || index>=size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return elements[index];
    }

    @Override
    public int indexOf(String element) {
        for (int i = 0; i < size; i++) {
            if (elements[i].equals(element)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public boolean isEmpty() {

        return this.size == 0;
    }

    @Override
    public String remove(int index) {

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        String removed = elements[index];

        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }
        elements[size - 1] = null;
        size--;

        return removed;
    }

    @Override
    public boolean remove(String element) {

        int index = indexOf(element);

        if (index == -1) {
            return false;
        }

        remove(index);
        return true;
    }

    @Override
    public String set(int index, String element) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        String old = elements[index];
        elements[index] = element;
        return old;
    }

    @Override
    public int getSize() {
        return this.size;
    }
}
