
package org.example;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

@Service
public class ProductService {

    private final ProductJpaRepository repository;

    public ProductService(ProductJpaRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Product create(ProductRequest request) {
        validate(request);

        if (repository.existsById(request.id())) {
            throw new IllegalArgumentException(
                    "Product ID already exists");
        }

        Product product = buildProduct(request);

        return repository.save(product);
    }

    @Transactional(readOnly = true)
    public List<Product> getAll(
            String category,
            String keyword,
            Double minPrice,
            Double maxPrice) {

        if ((minPrice != null && minPrice < 0)
                || (maxPrice != null && maxPrice < 0)) {
            throw new IllegalArgumentException(
                    "Price cannot be negative");
        }

        if (minPrice != null && maxPrice != null
                && minPrice > maxPrice) {
            throw new IllegalArgumentException(
                    "Minimum price cannot exceed maximum price");
        }

        return repository.findAll().stream()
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

    @Transactional(readOnly = true)
    public Product getById(int id) {
        validateId(id);

        return repository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product not found: " + id));
    }

    @Transactional
    public Product update(int id, ProductRequest request) {
        validateId(id);

        if (request == null) {
            throw new ProductNotFoundException("Product not found: " + id);
        }

        Product existing = getById(id);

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

        if (!existing.getClass().equals(updated.getClass())) {
            throw new IllegalArgumentException(
                    "Product type cannot be changed during update");
        }

        return repository.save(updated);
    }

    @Transactional
    public void delete(int id) {
        validateId(id);

        if (!repository.existsById(id)) {
            throw new IllegalArgumentException(
                    "Product not found: " + id);
        }

        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public int count() {
        return (int) repository.count();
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

        if (request.type() == null
                || (!request.type().equalsIgnoreCase("PHYSICAL")
                && !request.type().equalsIgnoreCase("DIGITAL"))) {
            throw new IllegalArgumentException(
                    "Product type must be PHYSICAL or DIGITAL");
        }
    }

    private void validateId(Integer id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "Product ID must be positive");
        }
    }
}
