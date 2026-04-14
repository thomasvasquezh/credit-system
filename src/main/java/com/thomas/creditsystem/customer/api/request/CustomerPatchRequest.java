package com.thomas.creditsystem.customer.api.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;

import java.math.BigDecimal;

public record CustomerPatchRequest(
        String firstName,

        String lastName,

        @Email(message = "email must be valid")
        String email,

        String phone,

        @DecimalMin(value = "0.01", message = "monthlyIncome must be greater than zero")
        BigDecimal monthlyIncome
) {
}
