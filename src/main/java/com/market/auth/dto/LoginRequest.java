package com.market.auth.dto;

public record LoginRequest(
        String username,
        String password
) {
}
