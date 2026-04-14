package com.thomas.creditsystem.product.api.request;

import com.thomas.creditsystem.customer.domain.CustomerStatus;
import com.thomas.creditsystem.product.domain.ProductStatus;
import jakarta.validation.constraints.NotNull;

public record ProductStatusUpdateRequest(
        @NotNull(message = "status is required")
        ProductStatus status
) {
}
