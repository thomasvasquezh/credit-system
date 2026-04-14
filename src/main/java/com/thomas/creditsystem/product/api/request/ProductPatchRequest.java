package com.thomas.creditsystem.product.api.request;

import com.thomas.creditsystem.product.domain.ProductType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

public record ProductPatchRequest(
        String name,
        ProductType type,

        @DecimalMin(value = "0.01", message = "minAmount must be greater than zero")
        BigDecimal minAmount,

        @DecimalMin(value = "0.01", message = "maxAmount must be greater than zero")
        BigDecimal maxAmount,

        @Min(value = 1, message = "minTermMonths must be at least 1")
        Integer minTermMonths,

        @Min(value = 1, message = "maxTermMonths must be at least 1")
        Integer maxTermMonths,

        @DecimalMin(value = "0.01", message = "interestRate must be greater than zero")
        BigDecimal interestRate
) {
}
