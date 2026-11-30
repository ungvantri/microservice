package com.example.order;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record CreateOrderRequest(
        @NotBlank String productId,
        @Min(1) int quantity,
        @NotBlank @Email String customerEmail) {
}
