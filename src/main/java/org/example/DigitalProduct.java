
package org.example;

public class DigitalProduct extends Product {

    private final double discountPercentage;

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
