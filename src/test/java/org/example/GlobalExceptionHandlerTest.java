
package org.example;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler =
            new GlobalExceptionHandler();

    @Test
    void shouldReturn400ForInvalidInput() {

        ResponseEntity<Map<String, Object>> response =
                handler.handleBadRequest(
                        new IllegalArgumentException("Invalid product price")
                );

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(400, response.getBody().get("status"));
        assertEquals("Invalid product price",
                response.getBody().get("message"));
    }

    @Test
    void shouldReturn404ForMissingProduct() {

        ResponseEntity<Map<String, Object>> response =
                handler.handleNotFound(
                        new ProductNotFoundException("Product not found: 100")
                );

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals(404, response.getBody().get("status"));
    }

    @Test
    void shouldReturn500ForUnexpectedError() {

        ResponseEntity<Map<String, Object>> response =
                handler.handleInternalError(
                        new RuntimeException("Database failure")
                );

        assertEquals(
                HttpStatus.INTERNAL_SERVER_ERROR,
                response.getStatusCode()
        );

        assertEquals(500, response.getBody().get("status"));

        assertEquals(
                "An unexpected error occurred. Please try again later.",
                response.getBody().get("message")
        );
    }
}
