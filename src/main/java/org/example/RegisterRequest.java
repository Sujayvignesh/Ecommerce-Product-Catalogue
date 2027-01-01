package org.example;

public record RegisterRequest(
        String username,
        String password
) {
}