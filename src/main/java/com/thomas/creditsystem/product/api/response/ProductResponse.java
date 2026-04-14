package com.thomas.creditsystem.product.api.response;

import com.thomas.creditsystem.product.domain.ProductStatus;
import com.thomas.creditsystem.product.domain.ProductType;

import java.math.BigDecimal;

public record ProductResponse(
        Long id,
        String name,
        ProductType type,
        BigDecimal minAmount,
        BigDecimal maxAmount,
        Integer minTermMonths,
        Integer maxTermMonths,
        BigDecimal interestRate,
        ProductStatus status
) {
}
