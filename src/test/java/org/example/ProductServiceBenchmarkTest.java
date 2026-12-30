
package org.example;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class ProductServiceBenchmarkTest {

    @Autowired
    private ProductJpaRepository repository;

    @Test
    @Transactional
    void shouldHandle15000Products() {

        repository.deleteAll();

        List<Product> products = new ArrayList<>();

        for (int i = 1; i <= 15000; i++) {
            products.add(new PhysicalProduct(
                    i,
                    "Product " + i,
                    100.0 + i,
                    "Electronics",
                    50.0
            ));
        }

        long startTime = System.nanoTime();

        repository.saveAll(products);
        repository.flush();

        long endTime = System.nanoTime();

        long totalProducts = repository.count();

        assertEquals(15000, totalProducts);

        System.out.println("================================");
        System.out.println("JPA PRODUCT BENCHMARK");
        System.out.println("Total products: " + totalProducts);
        System.out.println("Execution time: "
                + (endTime - startTime) / 1_000_000.0 + " ms");
        System.out.println("================================");
    }
}
