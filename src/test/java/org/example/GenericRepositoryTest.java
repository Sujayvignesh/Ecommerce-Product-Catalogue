
package org.example;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GenericRepositoryTest {

    @Test
    void shouldSaveAndFindProductInMap() {
        MapProductRepository repository = new MapProductRepository();

        Product product = new PhysicalProduct(
                1, "Laptop", 50000, "Electronics", 500
        );

        repository.save(product);

        assertTrue(repository.findById(1).isPresent());
        assertEquals(1, repository.count());
    }

    @Test
    void shouldReplaceDuplicateIdInMap() {
        MapProductRepository repository = new MapProductRepository();

        repository.save(new PhysicalProduct(
                1, "Laptop", 50000, "Electronics", 500
        ));

        repository.save(new PhysicalProduct(
                1, "Updated Laptop", 60000, "Electronics", 500
        ));

        assertEquals(1, repository.count());
        assertEquals("Updated Laptop",
                repository.findById(1).orElseThrow().getName());
    }

    @Test
    void shouldSaveAndFindProductInSet() {
        SetProductRepository repository = new SetProductRepository();

        repository.save(new DigitalProduct(
                2, "Software", 1000, "Software", 10
        ));

        assertTrue(repository.findById(2).isPresent());
        assertEquals(1, repository.count());
    }

    @Test
    void shouldSaveProductsInSortedOrder() {
        SortedListProductRepository repository =
                new SortedListProductRepository();

        repository.save(new PhysicalProduct(
                3, "Mouse", 500, "Electronics", 50
        ));

        repository.save(new PhysicalProduct(
                1, "Laptop", 50000, "Electronics", 500
        ));

        repository.save(new PhysicalProduct(
                2, "Keyboard", 1000, "Electronics", 100
        ));

        List<Product> products = repository.findAll();

        assertEquals(1, products.get(0).getId());
        assertEquals(2, products.get(1).getId());
        assertEquals(3, products.get(2).getId());
    }

    @Test
    void shouldDeleteProduct() {
        MapProductRepository repository = new MapProductRepository();

        repository.save(new PhysicalProduct(
                1, "Laptop", 50000, "Electronics", 500
        ));

        assertTrue(repository.deleteById(1));
        assertEquals(0, repository.count());
    }

    @Test
    void shouldRejectNullProduct() {
        MapProductRepository repository = new MapProductRepository();

        assertThrows(
                IllegalArgumentException.class,
                () -> repository.save(null)
        );
    }

    @Test
    void shouldRejectInvalidProductId() {
        MapProductRepository repository = new MapProductRepository();

        assertThrows(
                IllegalArgumentException.class,
                () -> repository.findById(0)
        );
    }

    @Test
    void shouldReturnFalseWhenDeletingMissingProduct() {
        MapProductRepository repository = new MapProductRepository();

        assertFalse(repository.deleteById(100));
    }
}
