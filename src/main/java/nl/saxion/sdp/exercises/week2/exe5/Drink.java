package nl.saxion.sdp.exercises.week2.exe5;


public class Drink extends Item {
    private int amountMl;
    private boolean containsAlco;

    public Drink(String name, double price, int amountMl, boolean containsAlco) {
        super(name, price);
        this.amountMl = amountMl;
        this.containsAlco = containsAlco;
    }

    public int getAmountMl() {
        return amountMl;
    }

    public boolean isContainsAlco() {
        return containsAlco;
    }

    @Override
    public String toString() {
        return super.toString() + " " + amountMl + "ml containsAlco: " + containsAlco;
    }
}
