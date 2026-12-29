# E-commerce Product Catalogue – OOP Business Hierarchy

## Project Overview
A Java 25 and Maven-based e-commerce product catalogue demonstrating object-oriented programming principles through a business logic model.

## OOP Concepts Implemented
- **Inheritance:** PhysicalProduct and DigitalProduct extend the abstract Product class.
- **Encapsulation:** Private final fields, getters and constructor validation.
- **Polymorphism:** Each product type implements its own final-price calculation.
- **Interface:** Sellable defines the common pricing contract.

## Features
- Create physical and digital products.
- Calculate product prices with shipping fees or discounts.
- Search products by name.
- Validate product details and reject invalid inputs.
- Store and process 5,000 product records.
- Measure execution time.
- JUnit 5 automated tests.

## Technology Stack
- Java 25
- Maven
- JUnit 5
- IntelliJ IDEA
- Git and GitHub
- GitHub Actions


## Performance Benchmark

Successfully processed 10,000 product records using three collection implementations.

| Repository | Records | Execution Time |
|---|---:|---:|
| HashMap | 10,000 | 102.4391 ms |
| HashSet | 10,000 | 7496.0196 ms |
| Sorted ArrayList | 10,000 | 1514.8729 ms |

### Observations
- HashMap achieved the fastest insertion time.
- HashSet does not guarantee insertion order.
- Sorted ArrayList maintains products in ascending ID order.
- HashSet and Sorted ArrayList have additional insertion overhead in the current implementations.

Execution times may vary depending on hardware and system load.



## Testing
Seven JUnit 5 tests cover:
- Physical product creation.
- Physical product pricing.
- Digital product pricing.
- Handling 5,000 products.
- Invalid product ID.
- Invalid discount.
- Null product handling.

## Design Decisions
- Used an abstract Product class to share common product details.
- Used the Sellable interface to define a pricing contract.
- Used separate subclasses for physical and digital pricing.
- Used an ArrayList for in-memory catalogue storage.

## Trade-offs and Limitations
- Product records are stored in memory and are not persistent.
- No database integration yet.
- The performance measurement is a simple local benchmark.
- Product update, delete and pagination features are not implemented.

## Security and Validation
- Validates product IDs, names, categories and prices.
- Validates shipping fees and discount percentages.
- Rejects null products and invalid search keywords.
- No credentials or sensitive configuration values are stored in the repository.

## Future Improvements
- Add database persistence.
- Implement product update and deletion.
- Add category filtering and pagination.
- Introduce larger performance benchmarks.

## Conclusion
Implemented an OOP-based e-commerce product catalogue using inheritance, encapsulation, polymorphism and interfaces. Successfully designed the application to process 5,000 product records with automated testing.


## Design Decisions

1. Created a generic repository interface using Java generics.
2. Used HashMap for fast product ID lookup.
3. Used HashSet for unique product storage.
4. Used ArrayList with sorting for ordered product storage.
5. Used Optional to handle missing product searches safely.
6. Used List.copyOf() to protect returned sorted-list data.
7. Reused the existing Product inheritance hierarchy.

## Complexity and Trade-offs

| Implementation | Lookup | Insertion | Main Advantage |
|---|---|---|---|
| HashMap | Average O(1) | Average O(1) | Fast ID lookup |
| HashSet | O(n) in this implementation | O(n) due to ID replacement scan | Unique product IDs |
| Sorted ArrayList | O(n) | O(n log n) sorting plus removal scan | Sorted output |

### Limitations
- Data is stored in memory.
- No database persistence.
- HashSet does not maintain insertion order.
- Current benchmark measures insertion and sorting overhead.
- No concurrent access protection is implemented.

## Security and Input Validation

- Rejects null products.
- Rejects null, zero and negative product IDs.
- Validates product fields through the Product constructors.
- Does not store credentials or sensitive data.
- Returns defensive copies of repository collections where applicable.

## Future Improvements

- Add database persistence.
- Improve sorted-list insertion using binary search.
- Add concurrent collection support.
- Add more performance benchmarks.
- Introduce pagination and category filtering.
