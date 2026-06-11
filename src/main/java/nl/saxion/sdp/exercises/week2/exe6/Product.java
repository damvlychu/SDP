package nl.saxion.sdp.exercises.week2.exe6;

public class Product {
    private String id;
    private String name;
    private int price;
    private int stock;

    public Product(String id, String name, int price, int stock) {
        if (id==null || id.isBlank() || name == null || name.isBlank() || getPrice() < 0 || getStock() < 0) {
            throw new IllegalArgumentException("Invalid product.");
        }
        this.id = id.trim();
        this.name = name.trim();
        this.price = price;
        this.stock = stock;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}
