
package org.example;

public record ProductRequest(
        Integer id,
        String name,
        double price,
        String category,
        String type,
        double shippingFee,
        double discountPercent
) {
}
