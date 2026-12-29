
package org.example;

import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ProductService {

    private final ConcurrentHashMap<Integer, Product> products =
            new ConcurrentHashMap<>();

    public Product create(ProductRequest request) {
        validate(request);

        Product product = buildProduct(request);

        if (products.putIfAbsent(product.getId(), product) != null) {
            throw new IllegalArgumentException(
                    "Product ID already exists");
        }

        return product;
    }

    public List<Product> getAll(
            String category,
            String keyword,
            Double minPrice,
            Double maxPrice) {

        if (minPrice != null && minPrice < 0
                || maxPrice != null && maxPrice < 0) {
            throw new IllegalArgumentException(
                    "Price cannot be negative");
        }

        if (minPrice != null && maxPrice != null
                && minPrice > maxPrice) {
            throw new IllegalArgumentException(
                    "Minimum price cannot exceed maximum price");
        }

        return products.values().stream()
                .filter(p -> category == null
                        || p.getCategory().equalsIgnoreCase(category))
                .filter(p -> keyword == null
                        || p.getName().toLowerCase()
                        .contains(keyword.toLowerCase()))
                .filter(p -> minPrice == null
                        || p.getPrice() >= minPrice)
                .filter(p -> maxPrice == null
                        || p.getPrice() <= maxPrice)
                .sorted(Comparator.comparingInt(Product::getId))
                .toList();
    }

    public Product getById(int id) {
        validateId(id);

        Product product = products.get(id);

        if (product == null) {
            throw new IllegalArgumentException(
                    "Product not found: " + id);
        }

        return product;
    }

    public Product update(int id, ProductRequest request) {
        validateId(id);

        if (request == null) {
            throw new IllegalArgumentException(
                    "Product request cannot be null");
        }

        getById(id);

        ProductRequest updatedRequest = new ProductRequest(
                id,
                request.name(),
                request.price(),
                request.category(),
                request.type(),
                request.shippingFee(),
                request.discountPercent()
        );

        validate(updatedRequest);

        Product updated = buildProduct(updatedRequest);
        products.put(id, updated);

        return updated;
    }
    public void delete(int id) {
        validateId(id);

        if (products.remove(id) == null) {
            throw new IllegalArgumentException(
                    "Product not found: " + id);
        }
    }

    public int count() {
        return products.size();
    }

    private Product buildProduct(ProductRequest request) {
        if ("PHYSICAL".equalsIgnoreCase(request.type())) {
            return new PhysicalProduct(
                    request.id(),
                    request.name(),
                    request.price(),
                    request.category(),
                    request.shippingFee()
            );
        }

        if ("DIGITAL".equalsIgnoreCase(request.type())) {
            return new DigitalProduct(
                    request.id(),
                    request.name(),
                    request.price(),
                    request.category(),
                    request.discountPercent()
            );
        }

        throw new IllegalArgumentException(
                "Product type must be PHYSICAL or DIGITAL");
    }

    private void validate(ProductRequest request) {
        if (request == null) {
            throw new IllegalArgumentException(
                    "Product request cannot be null");
        }

        validateId(request.id());

        if (request.name() == null || request.name().isBlank()) {
            throw new IllegalArgumentException(
                    "Product name is required");
        }

        if (request.category() == null
                || request.category().isBlank()) {
            throw new IllegalArgumentException(
                    "Product category is required");
        }

        if (!Double.isFinite(request.price())
                || request.price() < 0) {
            throw new IllegalArgumentException(
                    "Invalid product price");
        }
    }

    private void validateId(Integer id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "Product ID must be positive");
        }
    }
}
