package com.forge.dto;

public record AuthResponse(String token, String type) {
    public AuthResponse(String token) { this(token, "Bearer"); }
}
