package nl.saxion.sdp.exercises.week2.exe4;

public class Food {
    private String name;
    private String ingridients;
    private String diet;
    private String course;

    public Food(String name, String ingridients, String diet, String course) {
        this.name = name;
        this.ingridients = ingridients;
        this.diet = diet;
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public String getIngridients() {
        return ingridients;
    }

    public String getDiet() {
        return diet;
    }

    public String getCourse() {
        return course;
    }

    @Override
    public String toString() {
        return name + " INGRIDIENTS: (" + ingridients + ") DIET:(" + diet + ") COURSE:(" + course + ") ";
    }
}
