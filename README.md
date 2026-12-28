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

## Performance Test
- Records processed: 5,000
- Execution time: 9.6993 ms
- Total catalogue value: 12,477,500
- Result: Successful

Execution time may vary depending on system load.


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