
package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SortedListProductRepository
        implements GenericRepository<Product, Integer> {

    private final List<Product> products = new ArrayList<>();

    @Override
    public void save(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }

        products.removeIf(existing ->
                existing.getId() == product.getId());

        products.add(product);

        products.sort((first, second) ->
                Integer.compare(first.getId(), second.getId()));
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
        return List.copyOf(products);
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
