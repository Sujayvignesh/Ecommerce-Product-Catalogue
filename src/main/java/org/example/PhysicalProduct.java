
package org.example;

public class PhysicalProduct extends Product {

    private final double shippingFee;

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
