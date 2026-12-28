
package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductCatalogueTest {

    @Test
    void shouldAddPhysicalProduct() {
        ProductCatalogue catalogue = new ProductCatalogue();

        catalogue.addProduct(
                new PhysicalProduct(1, "Laptop", 50000, "Electronics", 500)
        );

        assertEquals(1, catalogue.getProductCount());
    }

    @Test
    void shouldCalculatePhysicalProductPrice() {
        Product product = new PhysicalProduct(
                1, "Laptop", 50000, "Electronics", 500
        );

        assertEquals(50500, product.getFinalPrice());
    }

    @Test
    void shouldCalculateDigitalProductPrice() {
        Product product = new DigitalProduct(
                2, "Software", 1000, "Software", 10
        );

        assertEquals(900, product.getFinalPrice());
    }

    @Test
    void shouldStore5000Products() {
        ProductCatalogue catalogue = new ProductCatalogue();

        for (int i = 1; i <= 5000; i++) {
            catalogue.addProduct(
                    new PhysicalProduct(
                            i, "Product " + i, 100, "Electronics", 10
                    )
            );
        }

        assertEquals(5000, catalogue.getProductCount());
    }

    @Test
    void shouldRejectInvalidProductId() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PhysicalProduct(
                        0, "Laptop", 50000, "Electronics", 500
                )
        );
    }

    @Test
    void shouldRejectInvalidDiscount() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new DigitalProduct(
                        1, "Software", 1000, "Software", 110
                )
        );
    }

    @Test
    void shouldRejectNullProduct() {
        ProductCatalogue catalogue = new ProductCatalogue();

        assertThrows(
                IllegalArgumentException.class,
                () -> catalogue.addProduct(null)
        );
    }
}
