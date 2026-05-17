package com.github.kayllou.cryptomarket.model.dto;

import java.time.LocalDateTime;

public record CryptoResponse(
        String id,
        String name,
        Double priceInUsd,
        LocalDateTime lastUpdated
){}
