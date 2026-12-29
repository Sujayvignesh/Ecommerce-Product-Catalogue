
package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductServiceBenchmarkTest {

    @Test
    void shouldHandle10000Products() {

        ProductService service = new ProductService();

        long start = System.nanoTime();

        for (int i = 1; i <= 10000; i++) {
            ProductRequest request = new ProductRequest(
                    i,
                    "Product " + i,
                    100.0 + i,
                    "Electronics",
                    "PHYSICAL",
                    50.0,
                    0.0
            );

            service.create(request);
        }

        long end = System.nanoTime();

        assertEquals(10000, service.count());
        assertEquals(10000, service.getAll(
                null, null, null, null).size());

        System.out.println("Total products: " + service.count());
        System.out.println("Execution time: "
                + (end - start) / 1_000_000.0 + " ms");
    }
}
