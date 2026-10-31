package com.eazybytes.eazybytes.dto;

public record PaymentIntentRequestDto(
        Long amount , String currency
) {
}
