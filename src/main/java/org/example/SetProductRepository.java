
package org.example;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class SetProductRepository
        implements GenericRepository<Product, Integer> {

    private final Set<Product> products = new HashSet<>();

    @Override
    public void save(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }

        products.removeIf(existing ->
                existing.getId() == product.getId());

        products.add(product);
    }

    @Override
    public Optional<Product> findById(Integer id) {
        validateId(id);

        return products.stream()
                .filter(product -> product.getId() == id)
                .findFirst();
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(products);
    }

    @Override
    public boolean deleteById(Integer id) {
        validateId(id);

        return products.removeIf(product ->
                product.getId() == id);
    }

    @Override
    public int count() {
        return products.size();
    }

    private void validateId(Integer id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid product ID");
        }
    }
}
