package nl.saxion.sdp.exercises.week3.exe6;


import nl.saxion.sdp.exercises.week3.ехе2.list2.MyArrayList;

public class Roll {
    private MyArrayList<Die<Integer>> dice;
    private int modifier;

    public Roll(int modifier, Die<Integer>[] dice) {
        this.modifier = modifier;
        this.dice = new MyArrayList<>();

        for (Die <Integer> d : dice) {
            this.dice.add(d);
        }
    }
    public int roll() {
        int total = 0;

        for (Die<Integer> die : dice) {
            total += die.roll();
        }

        return total + modifier;
    }

    public MyArrayList<Die<Integer>> getDice() {
        return dice;
    }

    public int getModifier() {
        return modifier;
    }
}
