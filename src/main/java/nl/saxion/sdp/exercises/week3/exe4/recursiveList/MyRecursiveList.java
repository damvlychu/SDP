package nl.saxion.sdp.exercises.week3.exe4.recursiveList;

public class MyRecursiveList<T> implements RecursiveList<T> {

    private T value;
    private MyRecursiveList<T> rest;

    public MyRecursiveList() {
        this.value = null;
        this.rest = null;
    }

    @Override
    public void add(T value) {
        if (value == null){
            throw new IllegalArgumentException();
        }
        if (isEmpty()){
            this.value = value;
            this.rest = new MyRecursiveList<>();
        } else {
            rest.add(value);
        }

    }

    @Override
    public boolean remove(T value) {
        if (isEmpty()){
            return false;
        }
        if (value.equals(this.value)){

            if (rest == null || isEmpty()){
                this.value = null;
                this.rest = null;
            }else {
                this.value = rest.value;
                this.rest = rest.rest;
            }
            return true;
        }
        return rest.remove(value);
    }

    @Override
    public boolean contains(T value) {
        if (isEmpty()){
            return false;
        }
        if (value.equals(this.value)){
            return true;
        }
        return rest.contains(value);
    }

    @Override
    public int getCount() {
        if (isEmpty()){
            return 0;
        }

        return 1 + rest.getCount();
    }

    @Override
    public boolean isEmpty() {
        return value == null;
    }

    @Override
    public void clear() {
        if (isEmpty()){
            return;
        }
        value = null;
        rest = null;
    }
}