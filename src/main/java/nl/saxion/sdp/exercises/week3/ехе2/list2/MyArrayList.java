package nl.saxion.sdp.exercises.week3.ехе2.list2;

import java.util.Iterator;

public class MyArrayList<T> implements MyList<T>, Iterable<T> {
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

        if (size==elements.length) {
            growArray(size*2);
        }
        elements[size] = element;
        size++;
        return true;
    }

    @Override
    public void add(int index, T element) {
        if (size >= elements.length) {
            growArray(elements.length*2);
        }
        if (index<0 || index>=size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        for (int i=size; i>index; i--) {
            elements[i] = elements[i-1];
        }
        elements[index] = element;
        size++;
    }

    @Override
    public void clear() {
        for (int i = 0; i < size; i++) {
            elements[i] = null;
        }
        size = 0;
    }

    @Override
    public boolean contains(T element) {
        for (int i=0; i<size; i++) {
            if (elements[i]==element) {
                return true;
            }
        }
        return false;
    }

    @Override
    public T get(int index) {
        if (index<0 || index>=size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return elements[index];
    }

    @Override
    public int indexOf(T element) {
        for (int i=0; i<size; i++) {
            if (elements[i]==element) {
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
    public T remove(int index) {
        if (index<0 || index>=size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        T old = elements[index];

        for (int i=index; i< size -1; i++) {
            elements[i] = elements[i+1];
        }
        elements[size-1] = null;
        size--;
        return old;
    }

    @Override
    public boolean remove(T element) {
        int index = indexOf(element);
        if (index == -1) {
            return false;
        }
        remove(index);
        return true;
    }

    @Override
    public T set(int index, T element) {
        if (index<0 || index>=size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        T old = elements[index];
        elements[index] = element;
        return old;
    }

    @Override
    public int getSize() {
        return this.size;
    }


    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < size;
            }

            @Override
            public T next() {
                return elements[index++];
            }
        };
    }
}
