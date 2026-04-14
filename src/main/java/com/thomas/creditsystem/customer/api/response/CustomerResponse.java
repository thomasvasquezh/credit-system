package com.thomas.creditsystem.customer.api.response;

import com.thomas.creditsystem.customer.domain.CustomerStatus;

import java.math.BigDecimal;

public record CustomerResponse(
        Long id,
        String documentType,
        String documentNumber,
        String firstName,
        String lastName,
        String email,
        String phone,
        BigDecimal monthlyIncome,
        CustomerStatus status
) {
}
