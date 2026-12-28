
package org.example;

import java.util.ArrayList;
import java.util.List;

public class ProductCatalogue {

    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }

        products.add(product);
    }

    public List<Product> getAllProducts() {
        return List.copyOf(products);
    }

    public int getProductCount() {
        return products.size();
    }

    public List<Product> searchByName(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            throw new IllegalArgumentException("Search keyword is required");
        }

        return products.stream()
                .filter(product -> product.getName()
                        .toLowerCase()
                        .contains(keyword.toLowerCase()))
                .toList();
    }

    public double calculateTotalValue() {
        return products.stream()
                .mapToDouble(Product::getFinalPrice)
                .sum();
    }
}
