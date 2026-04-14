package com.thomas.creditsystem.product.api;

import com.thomas.creditsystem.product.api.request.ProductCreateRequest;
import com.thomas.creditsystem.product.api.request.ProductPatchRequest;
import com.thomas.creditsystem.product.api.request.ProductStatusUpdateRequest;
import com.thomas.creditsystem.product.api.request.ProductUpdateRequest;
import com.thomas.creditsystem.product.api.response.ProductResponse;
import com.thomas.creditsystem.product.application.ProductService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductCreateRequest request){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> findAll(){
        return ResponseEntity.ok(productService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> findById(@PathVariable Long id){
        return ResponseEntity.ok(productService.findById(id));

    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody ProductUpdateRequest request){
        return ResponseEntity.ok(productService.update(id, request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProductResponse> patch(
            @PathVariable Long id,
            @Valid @RequestBody ProductPatchRequest request
    ) {
        return ResponseEntity.ok(productService.patch(id, request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ProductResponse> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody ProductStatusUpdateRequest request
    ) {
        return ResponseEntity.ok(productService.updateStatus(id, request));
    }


}
