package com.thomas.creditsystem.product.infrastructure;

import com.thomas.creditsystem.product.domain.Product;
import com.thomas.creditsystem.product.domain.ProductStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product,Long> {

    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name, Long id);

    Optional<Product> findByIdAndStatus(Long id, ProductStatus status);


}
