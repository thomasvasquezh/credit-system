package com.thomas.creditsystem.product.application;


import com.thomas.creditsystem.common.BusinessException;
import com.thomas.creditsystem.common.NotFoundException;
import com.thomas.creditsystem.product.api.request.ProductCreateRequest;
import com.thomas.creditsystem.product.api.request.ProductPatchRequest;
import com.thomas.creditsystem.product.api.request.ProductStatusUpdateRequest;
import com.thomas.creditsystem.product.api.request.ProductUpdateRequest;
import com.thomas.creditsystem.product.api.response.ProductResponse;
import com.thomas.creditsystem.product.domain.Product;
import com.thomas.creditsystem.product.domain.ProductStatus;
import com.thomas.creditsystem.product.infrastructure.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Transactional
    public ProductResponse create(ProductCreateRequest request) {
        validateRanges(
                request.minAmount(),
                request.maxAmount(),
                request.minTermMonths(),
                request.maxTermMonths()
        );

        validateDuplicateName(request.name());

        Product product = productMapper.toDomain(request);
        product.setStatus(ProductStatus.ACTIVE);

        Product savedProduct = productRepository.save(product);
        return productMapper.toResponse(savedProduct);
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> findAll() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProductResponse findById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found with id " + id));

        return productMapper.toResponse(product);
    }

    @Transactional
    public ProductResponse update(Long id, ProductUpdateRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found with id " + id));

        validateRanges(
                request.minAmount(),
                request.maxAmount(),
                request.minTermMonths(),
                request.maxTermMonths()
        );

        validateDuplicateNameForUpdate(id, request.name());

        productMapper.updateProductFromRequest(request,product);

        Product updatedProduct = productRepository.save(product);
        return productMapper.toResponse(updatedProduct);
    }

    @Transactional
    public ProductResponse patch(Long id, ProductPatchRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found with id " + id));

        if (request.name() != null && request.name().isBlank()) {
            throw new BusinessException("The product name cannot be blank");
        }

        if (request.name() != null && !request.name().equals(product.getName())) {
            if (productRepository.existsByNameAndIdNot(request.name(), id)) {
                throw new BusinessException("The product name is already registered by another product");
            }
        }

        productMapper.patchProductFromRequest(request,product);

        validateRanges(
                product.getMinAmount(),
                product.getMaxAmount(),
                product.getMinTermMonths(),
                product.getMaxTermMonths()
        );


        Product updatedProduct = productRepository.save(product);
        return productMapper.toResponse(updatedProduct);
    }


    @Transactional
    public ProductResponse updateStatus(Long id, ProductStatusUpdateRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found with id " + id));

        product.setStatus(request.status());

        Product updatedProduct = productRepository.save(product);
        return productMapper.toResponse(updatedProduct);
    }


    private void validateDuplicateName(String name) {
        if (productRepository.existsByName(name)) {
            throw new BusinessException("The product name is already registered");
        }
    }

    private void validateDuplicateNameForUpdate(Long id, String name) {
        if (productRepository.existsByNameAndIdNot(name, id)) {
            throw new BusinessException("The product name is already registered by another product");
        }
    }

    private void validateRanges(
            BigDecimal minAmount,
            BigDecimal maxAmount,
            Integer minTermMonths,
            Integer maxTermMonths
    ) {

        if (minAmount.compareTo(maxAmount)>0) {
            throw new BusinessException("minAmount cannot be greater than maxAmount");
        }
        if (minTermMonths > maxTermMonths) {
            throw new BusinessException("minTermMonths cannot be greater than maxTermMonths");
        }
    }


}
