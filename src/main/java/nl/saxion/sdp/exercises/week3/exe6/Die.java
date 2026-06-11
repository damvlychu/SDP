package nl.saxion.sdp.exercises.week3.exe6;


import nl.saxion.sdp.exercises.week3.ехе2.list2.MyArrayList;

import java.util.Random;

public class Die<T> {

    private final MyArrayList<T> sides;
    private final Random random;

    public Die(T[] sides) {
        if (sides == null || sides.length == 0) {
            throw new IllegalArgumentException("Die must have at least one side");
        }

        this.sides = new MyArrayList<>();
        this.random = new Random();

        for (T side : sides) {
            this.sides.add(side);
        }
    }

    public T roll() {
        int index = random.nextInt(sides.getSize());
        return sides.get(index);
    }

    public MyArrayList<T> getSides() {
        return sides;
    }
}