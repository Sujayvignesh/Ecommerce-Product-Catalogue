
package org.example;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("DIGITAL")
public class DigitalProduct extends Product {

    @Column
    private double discountPercentage;

    protected DigitalProduct() {
        // Required by Hibernate
    }

    public DigitalProduct(
            int id,
            String name,
            double price,
            String category,
            double discountPercentage
    ) {
        super(id, name, price, category);

        if (!Double.isFinite(discountPercentage)
                || discountPercentage < 0
                || discountPercentage > 100) {
            throw new IllegalArgumentException("Invalid discount percentage");
        }

        this.discountPercentage = discountPercentage;
    }

    @Override
    public double getFinalPrice() {
        return getPrice() * (1 - discountPercentage / 100);
    }

    public double getDiscountPercentage() {
        return discountPercentage;
    }
}
