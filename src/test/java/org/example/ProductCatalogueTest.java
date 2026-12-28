
package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductCatalogueTest {

    @Test
    void shouldAddProduct() {
        ProductCatalogue catalogue = new ProductCatalogue();

        catalogue.addProduct(
                new Product(1, "Laptop", 50000, "Electronics")
        );

        assertEquals(1, catalogue.getProductCount());
    }

    @Test
    void shouldStore5000Products() {
        ProductCatalogue catalogue = new ProductCatalogue();

        for (int i = 1; i <= 5000; i++) {
            catalogue.addProduct(
                    new Product(i, "Product " + i, 100, "Electronics")
            );
        }

        assertEquals(5000, catalogue.getProductCount());
    }

    @Test
    void shouldSearchProductsByName() {
        ProductCatalogue catalogue = new ProductCatalogue();

        catalogue.addProduct(
                new Product(1, "Laptop", 50000, "Electronics")
        );

        assertEquals(1, catalogue.searchByName("lap").size());
    }

    @Test
    void shouldRejectBlankSearch() {
        ProductCatalogue catalogue = new ProductCatalogue();

        assertThrows(
                IllegalArgumentException.class,
                () -> catalogue.searchByName(" ")
        );
    }

    @Test
    void shouldRejectInvalidProduct() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Product(0, "Laptop", 50000, "Electronics")
        );
    }
}
