
package org.example;

public abstract class Product implements Sellable {

    private final int id;
    private final String name;
    private final double price;
    private final String category;

    public Product(int id, String name, double price, String category) {

        if (id <= 0) {
            throw new IllegalArgumentException("Product ID must be positive");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name is required");
        }

        if (price < 0 || !Double.isFinite(price)) {
            throw new IllegalArgumentException("Invalid product price");
        }

        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Category is required");
        }

        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }
}
