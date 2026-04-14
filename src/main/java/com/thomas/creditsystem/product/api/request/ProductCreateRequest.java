package com.thomas.creditsystem.product.api.request;

import com.thomas.creditsystem.product.domain.ProductType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductCreateRequest(

        @NotBlank(message = "name is required")
        String name,

        @NotNull(message = "type is required")
        ProductType type,

        @NotNull(message = "minAmount is required")
        @DecimalMin(value = "0.01", message = "minAmount must be greater than zero")
        BigDecimal minAmount,

        @NotNull(message = "maxAmount is required")
        @DecimalMin(value = "0.01", message = "maxAmount must be greater than zero")
        BigDecimal maxAmount,

        @NotNull(message = "minTermMonths is required")
        @Min(value = 1, message = "minTermMonths must be at least 1")
        Integer minTermMonths,

        @NotNull(message = "maxTermMonths is required")
        @Min(value = 1, message = "maxTermMonths must be at least 1")
        Integer maxTermMonths,

        @NotNull(message = "interestRate is required")
        @DecimalMin(value = "0.01", message = "interestRate must be greater than zero")
        BigDecimal interestRate
) {
}
