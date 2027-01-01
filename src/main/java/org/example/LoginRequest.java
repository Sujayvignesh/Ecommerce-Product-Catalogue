package org.example;

public record LoginRequest(
        String username,
        String password
) {
}