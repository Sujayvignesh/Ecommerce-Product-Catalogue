# E-commerce Product Catalogue

## Project Overview

A Java 25 and Maven-based e-commerce product catalogue demonstrating object-oriented programming, Java Collections Framework, generic repositories, and Spring Boot REST API development.

## Technology Stack

- Java 25
- Spring Boot 4.2.1
- Spring Web MVC
- Maven
- JUnit 5
- ConcurrentHashMap
- IntelliJ IDEA
- Git and GitHub
- GitHub Actions

## OOP Concepts Implemented

- **Inheritance:** PhysicalProduct and DigitalProduct extend the abstract Product class.
- **Encapsulation:** Private fields, getters and constructor validation.
- **Polymorphism:** Each product type implements its own final-price calculation.
- **Interface:** Sellable defines the common pricing contract.
- **Generics:** GenericRepository supports reusable repository operations.

## Features

- Create physical and digital products.
- Calculate product prices with shipping fees or discounts.
- Search products by name.
- Store and process 10,000 product records.
- Implement CRUD operations.
- Filter products by category, keyword and price range.
- Validate product details and reject invalid inputs.
- Handle duplicate product IDs.
- REST API with JSON request and response support.
- Configure Cross-Origin Resource Sharing (CORS).
- Global exception handling.
- JUnit automated tests.
- Performance benchmarking.

## REST API Implementation

Implemented a Spring Boot REST API using `@RestController` and `ProductService`.

### API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/products` | Create a product |
| GET | `/api/products` | Retrieve all products |
| GET | `/api/products/{id}` | Retrieve a product by ID |
| PUT | `/api/products/{id}` | Update a product |
| DELETE | `/api/products/{id}` | Delete a product |

### Query Parameters

The GET endpoint supports:

- `category` – Filter by product category.
- `keyword` – Search product names.
- `minPrice` – Minimum product price.
- `maxPrice` – Maximum product price.

Example:

`GET /api/products?category=Electronics&minPrice=1000&maxPrice=80000`

### Sample JSON Request

```json
{
  "id": 10001,
  "name": "Gaming Laptop",
  "price": 75000,
  "category": "Electronics",
  "type": "PHYSICAL",
  "shippingFee": 500,
  "discountPercent": 0
}
```

### Validation and Error Handling

- Validates product IDs, names, categories and prices.
- Rejects duplicate product IDs.
- Rejects invalid price ranges.
- Supports PHYSICAL and DIGITAL product types.
- Uses `@RestControllerAdvice` for centralized exception handling.
- Configures CORS through application properties.

## Performance Benchmark – Collections Framework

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

## Performance Benchmark – REST API Service

Tested the in-memory ProductService with 10,000 product records.

| Metric | Result |
|---|---:|
| Total products created | 10,000 |
| Execution time | 81.7934 ms |
| Product count verification | Passed |
| Retrieval verification | Passed |

*Execution times may vary depending on hardware and system load. The service benchmark measures in-memory creation and retrieval, not HTTP request throughput.*

## Design Decisions

1. Created a generic repository interface using Java generics.
2. Used HashMap for fast product ID lookup.
3. Used HashSet for unique product storage.
4. Used ArrayList with sorting for ordered product storage.
5. Used Optional to handle missing product searches safely.
6. Used List.copyOf() to protect returned sorted-list data.
7. Reused the existing Product inheritance hierarchy.
8. Used ConcurrentHashMap in ProductService for in-memory product storage.
9. Separated REST controller and business logic into different classes.
10. Used centralized exception handling for API errors.

## Testing

Successfully executed **16 automated JUnit tests**.

| Test Class | Tests |
|---|---:|
| GenericRepositoryTest | 8 |
| ProductCatalogueTest | 7 |
| ProductServiceBenchmarkTest | 1 |
| **Total** | **16** |

**Test Results:** 16 passed, 0 failures, 0 errors, 0 skipped.

Additional manual API testing covered:

- Product creation, retrieval, updating and deletion.
- Category and keyword filtering.
- Minimum and maximum price filtering.
- Invalid product IDs.
- Invalid price ranges.
- CORS preflight request.

## Complexity and Trade-offs

| Implementation | Lookup | Insertion | Main Advantage |
|---|---|---|---|
| HashMap | Average O(1) | Average O(1) | Fast ID lookup |
| HashSet | O(n) in this implementation | O(n) due to ID replacement scan | Unique product IDs |
| Sorted ArrayList | O(n) | O(n log n) sorting plus removal scan | Sorted output |

## Security and Validation

- Rejects null products.
- Rejects null, zero and negative product IDs.
- Validates product fields.
- Checks price ranges and duplicate IDs.
- Restricts CORS to the configured allowed origin.
- Does not store credentials or sensitive configuration values.
- Returns structured error responses.

## Trade-offs and Limitations

- Product records are stored in memory and are not persistent.
- No database integration yet.
- The performance measurements are local benchmarks.
- No authentication or authorization implemented.
- No pagination implemented.
- CORS currently uses a single configured allowed origin.

## How to Run

### Run automated tests

```bash
mvn clean test
```

### Start the Spring Boot application

```bash
mvn spring-boot:run
```

The API starts at:

`http://localhost:8080`

### Build the application

```bash
mvn clean package
```

## Future Improvements

- Add database persistence.
- Implement authentication and authorization.
- Introduce pagination.
- Improve sorted-list insertion using binary search.
- Add concurrent access and API load testing.
- Expand automated integration testing.

## Conclusion

Developed an e-commerce product catalogue using Java OOP principles, generic repositories, Java Collections Framework and Spring Boot REST API. Implemented CRUD operations, filtering, validation, exception handling and CORS configuration. Successfully verified 16 automated tests and benchmarked the application with 10,000 product records.

### Day 15 – JPA and Hibernate Benchmark

- Database: H2 In-Memory Database (testing)
- ORM: Hibernate 7.4.18
- Repository: Spring Data JPA
- Total records: 15,000
- Execution time: 751.8184 ms
- JDBC batch size: 100
- Tests passed: 16
- Failures: 0
- Errors: 0

Result: Successfully persisted and verified
15,000 product records using Spring Data JPA.