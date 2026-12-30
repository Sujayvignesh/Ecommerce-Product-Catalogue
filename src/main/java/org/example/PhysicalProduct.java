
package org.example;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("PHYSICAL")
public class PhysicalProduct extends Product {

    @Column
    private double shippingFee;

    protected PhysicalProduct() {
        // Required by Hibernate
    }

    public PhysicalProduct(
            int id,
            String name,
            double price,
            String category,
            double shippingFee
    ) {
        super(id, name, price, category);

        if (shippingFee < 0 || !Double.isFinite(shippingFee)) {
            throw new IllegalArgumentException("Invalid shipping fee");
        }

        this.shippingFee = shippingFee;
    }

    @Override
    public double getFinalPrice() {
        return getPrice() + shippingFee;
    }

    public double getShippingFee() {
        return shippingFee;
    }
}
