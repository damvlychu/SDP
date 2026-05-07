package nl.saxion.sdp.exercises.week2.exe5;

public class Food extends  Item {
    private int forHowManyPeople;
    private boolean isHot;

    public Food(String name, double price, int forHowManyPeople, boolean isHot) {
        super(name, price);
        this.forHowManyPeople = forHowManyPeople;
        this.isHot = isHot;
    }

    public int getForHowManyPeople() {
        return forHowManyPeople;
    }

    public boolean isHot() {
        return isHot;
    }

    @Override
    public String toString() {
        return super.toString() + " suitable for: " + forHowManyPeople + " isHot: " + isHot;
    }
}
