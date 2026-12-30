
package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GlobalErrorBenchmarkTest {

    @Test
    void benchmarkErrorHandlingWith15000Records() {

        GlobalExceptionHandler handler =
                new GlobalExceptionHandler();

        int totalRecords = 15000;

        long startTime = System.nanoTime();

        for (int i = 1; i <= totalRecords; i++) {

            var response = handler.handleBadRequest(
                    new IllegalArgumentException(
                            "Invalid product request: " + i
                    )
            );

            assertEquals(400, response.getStatusCode().value());
        }

        long endTime = System.nanoTime();

        double executionTime =
                (endTime - startTime) / 1_000_000.0;

        System.out.println("================================");
        System.out.println("GLOBAL ERROR HANDLING BENCHMARK");
        System.out.println("Total requests: " + totalRecords);
        System.out.println("Execution time: " + executionTime + " ms");
        System.out.println("================================");

        assertEquals(15000, totalRecords);
    }
}
