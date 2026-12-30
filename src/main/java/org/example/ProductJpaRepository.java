
package org.example;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductJpaRepository
        extends JpaRepository<Product, Integer> {

    // Find products by category
    List<Product> findByCategoryIgnoreCase(String category);

    // Search products by name
    List<Product> findByNameContainingIgnoreCase(String keyword);

    // Custom JPQL: Find products within a price range
    @Query("""
            SELECT p FROM Product p
            WHERE p.price BETWEEN :minPrice AND :maxPrice
            ORDER BY p.price ASC
            """)
    List<Product> findProductsByPriceRange(
            @Param("minPrice") double minPrice,
            @Param("maxPrice") double maxPrice
    );

    // Custom JPQL: Search by category and keyword
    @Query("""
            SELECT p FROM Product p
            WHERE LOWER(p.category) = LOWER(:category)
            AND LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
            """)
    List<Product> searchByCategoryAndKeyword(
            @Param("category") String category,
            @Param("keyword") String keyword
    );

    // Custom JPQL: Find physical products
    @Query("""
            SELECT p FROM PhysicalProduct p
            WHERE p.shippingFee <= :maxShippingFee
            """)
    List<PhysicalProduct> findPhysicalProductsByShippingFee(
            @Param("maxShippingFee") double maxShippingFee
    );

    // Custom JPQL: Find digital products by discount
    @Query("""
            SELECT p FROM DigitalProduct p
            WHERE p.discountPercentage >= :minimumDiscount
            """)
    List<DigitalProduct> findDigitalProductsByDiscount(
            @Param("minimumDiscount") double minimumDiscount
    );
}
