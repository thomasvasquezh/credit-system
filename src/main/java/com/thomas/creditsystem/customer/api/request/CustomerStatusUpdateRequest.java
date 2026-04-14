package com.thomas.creditsystem.customer.api.request;

import com.thomas.creditsystem.customer.domain.CustomerStatus;
import com.thomas.creditsystem.product.domain.ProductStatus;
import jakarta.validation.constraints.NotNull;

public record CustomerStatusUpdateRequest(
        @NotNull(message = "status is required")
        CustomerStatus status
) {
}
