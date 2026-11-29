
package com.voyagecraft.auth.controller;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import com.voyagecraft.auth.security.JwtUtil;

@RestController
@RequestMapping({ "/auth", "/api/auth" })
public class AuthController {

    private final JwtUtil jwtUtil;

    @Value("${auth.instance-name:auth-service1}")
    private String instanceName;

    // Temporary user storage
    private final Map<String, String> users =
            new ConcurrentHashMap<>();

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    // REGISTER
    @PostMapping("/register")
    public Map<String, String> register(
            @RequestBody Map<String, String> user) {

        String username = user.get("username");
        String password = user.get("password");

        if (username == null || username.isBlank()
                || password == null || password.isBlank()) {

            return Map.of(
                    "message", "Username and password are required",
                    "instance", instanceName
            );
        }

        String existing = users.putIfAbsent(username, password);

        if (existing != null) {
            return Map.of(
                    "message", "Username already exists",
                    "instance", instanceName
            );
        }

        return Map.of(
                "message", "Registration successful",
                "username", username,
                "instance", instanceName
        );
    }

    // LOGIN
    @PostMapping("/login")
    public Map<String, String> login(
            @RequestBody Map<String, String> user) {

        String username = user.get("username");
        String password = user.get("password");

        if (username != null && password != null
                && users.containsKey(username)
                && users.get(username).equals(password)) {

            String token = jwtUtil.generateToken(username);

            return Map.of(
                    "message", "Login successful",
                    "username", username,
                    "token", token,
                    "instance", instanceName
            );
        }

        return Map.of(
                "message", "Invalid username or password",
                "instance", instanceName
        );
    }

    // LOGOUT
    @PostMapping("/logout")
    public Map<String, String> logout() {

        return Map.of(
                "message", "Logout successful",
                "instance", instanceName
        );
    }

    // VIEW USERS
    @GetMapping("/users")
    public Map<String, Object> getAllUsers() {

        return Map.of(
                "totalUsers", users.size(),
                "users", users.keySet(),
                "instance", instanceName
        );
    }
}
