package com.thomas.creditsystem.customer.infrastructure;

import com.thomas.creditsystem.customer.domain.Customer;
import com.thomas.creditsystem.customer.domain.CustomerStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer,Long> {

    boolean existsByDocumentNumber(String documentNumber);

    boolean existsByEmail(String email);

    boolean existsByDocumentNumberAndIdNot(String documentNumber, Long id);

    boolean existsByEmailAndIdNot(String email, Long id);

    Optional<Customer> findByIdAndStatus(Long id, CustomerStatus status);

}
