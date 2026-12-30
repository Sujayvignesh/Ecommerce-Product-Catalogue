
package org.example;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(
        name = "product_type",
        discriminatorType = DiscriminatorType.STRING
)
public abstract class Product implements Sellable {

    @Id
    private int id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private double price;

    @Column(nullable = false)
    private String category;

    protected Product() {
        // Required by Hibernate
    }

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
