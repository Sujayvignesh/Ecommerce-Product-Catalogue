
package org.example;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;

@Service
public class AuthService {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(
            AppUserRepository userRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {

        if (request == null ||
                request.username() == null ||
                request.username().isBlank()) {
            throw new IllegalArgumentException("Username is required");
        }

        String username = request.username().trim();

        if (username.length() < 3 || username.length() > 30) {
            throw new IllegalArgumentException(
                    "Username must contain 3 to 30 characters"
            );
        }

        if (request.password() == null ||
                request.password().isBlank() ||
                request.password().length() < 8 ||
                request.password().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters and not exceed 72 UTF-8 bytes"
            );
        }

        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username already exists");
        }

        AppUser user = new AppUser(
                username,
                passwordEncoder.encode(request.password()),
                "USER"
        );

        userRepository.save(user);

        String token = jwtService.generateToken(username);

        return new AuthResponse(token, "Bearer", username, "USER");
    }

    public AuthResponse login(LoginRequest request) {

        if (request == null ||
                request.username() == null ||
                request.username().isBlank() ||
                request.password() == null ||
                request.password().isBlank()) {
            throw new IllegalArgumentException(
                    "Username and password are required"
            );
        }

        String username = request.username().trim();

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        username,
                        request.password()
                )
        );

        AppUser user = userRepository
                .findByUsername(username)
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid credentials")
                );

        String token = jwtService.generateToken(user.getUsername());

        return new AuthResponse(
                token,
                "Bearer",
                user.getUsername(),
                user.getRole()
        );
    }
}
