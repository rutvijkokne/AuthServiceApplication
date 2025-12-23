package com.market.auth.dto;

public record RegisterRequest(
        String username,
        String password
) {
}