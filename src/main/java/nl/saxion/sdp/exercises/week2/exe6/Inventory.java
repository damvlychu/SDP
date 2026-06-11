package nl.saxion.sdp.exercises.week2.exe6;

import java.util.ArrayList;

public class Inventory {
    private ArrayList<Product> products;

    public Inventory() {
        products = new ArrayList<>();
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(String productId) {
        Product productToRemove = products.stream().filter(p -> p.getId().equals(productId)).findFirst().orElse(null);
        if (productToRemove == null) {
            throw new IllegalArgumentException("Product not found in inventory.");
        }
        products.remove(productToRemove);
    }

    public void updateProductStock(String productId, int newStock) {
        Product productToUpdate = products.stream().filter(p -> p.getId().equals(productId)).findFirst().orElse(null);
        if (productToUpdate == null) {
            throw new IllegalArgumentException("Product not found in inventory.");
        }
        if (newStock < 0) {
            throw new IllegalArgumentException("Invalid stock value.");
        }
        productToUpdate.setStock(newStock);
    }

    public double getTotalInventoryValue() {
        return products.stream().mapToDouble(product -> product.getPrice() * product.getStock()).sum();
    }
}