package com.thomas.creditsystem.customer.api.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CustomerUpdateRequest(

        @NotBlank(message = "documentType is required")
        String documentType,

        @NotBlank(message = "documentNumber is required")
        String documentNumber,

        @NotBlank(message = "firstName is required")
        String firstName,

        @NotBlank(message = "lastName is required")
        String lastName,

        @NotBlank(message = "email is required")
        @Email(message = "email must be valid")
        String email,

        @NotBlank(message = "phone is required")
        String phone,

        @NotNull(message = "monthlyIncome is required")
        @DecimalMin(value = "0.01", message = "monthlyIncome must be greater than zero")
        BigDecimal monthlyIncome
) {
}
