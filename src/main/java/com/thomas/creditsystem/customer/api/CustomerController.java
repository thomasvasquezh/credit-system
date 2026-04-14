package com.thomas.creditsystem.customer.api;

import com.thomas.creditsystem.customer.api.request.CustomerCreateRequest;
import com.thomas.creditsystem.customer.api.request.CustomerPatchRequest;
import com.thomas.creditsystem.customer.api.request.CustomerStatusUpdateRequest;
import com.thomas.creditsystem.customer.api.request.CustomerUpdateRequest;
import com.thomas.creditsystem.customer.api.response.CustomerResponse;
import com.thomas.creditsystem.customer.application.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<CustomerResponse> create(@Valid @RequestBody CustomerCreateRequest request){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(customerService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<CustomerResponse>> findAll() {
        return ResponseEntity.ok(customerService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(customerService.findByid(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody CustomerUpdateRequest request
    ) {
        return ResponseEntity.ok(customerService.update(id, request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<CustomerResponse> patch(
            @PathVariable Long id,
            @Valid @RequestBody CustomerPatchRequest request
    ) {
        return ResponseEntity.ok(customerService.patch(id, request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<CustomerResponse> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody CustomerStatusUpdateRequest request
    ) {
        return ResponseEntity.ok(customerService.updateStatus(id, request));
    }
}
