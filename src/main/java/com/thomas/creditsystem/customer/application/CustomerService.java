package com.thomas.creditsystem.customer.application;

import com.thomas.creditsystem.common.BusinessException;
import com.thomas.creditsystem.common.NotFoundException;
import com.thomas.creditsystem.customer.api.request.CustomerCreateRequest;
import com.thomas.creditsystem.customer.api.request.CustomerPatchRequest;
import com.thomas.creditsystem.customer.api.request.CustomerStatusUpdateRequest;
import com.thomas.creditsystem.customer.api.request.CustomerUpdateRequest;
import com.thomas.creditsystem.customer.api.response.CustomerResponse;
import com.thomas.creditsystem.customer.domain.Customer;
import com.thomas.creditsystem.customer.domain.CustomerStatus;
import com.thomas.creditsystem.customer.infrastructure.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.View;


import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    public CustomerResponse create(CustomerCreateRequest request){
        validateDuplicates(request.documentNumber(), request.email());

        Customer customer = customerMapper.toDomain(request);
        customer.setStatus(CustomerStatus.ACTIVE);

        Customer saved = customerRepository.save(customer);
        return customerMapper.toResponse(saved);
    }

    public CustomerResponse findByid(Long id){
        Customer customer = customerRepository.findById(id)
                .orElseThrow(()-> new NotFoundException("Customer not found with id " + id));
        return customerMapper.toResponse(customer);
    }

    public List<CustomerResponse> findAll(){
        return customerRepository.findAll()
                .stream()
                .map(customerMapper::toResponse)
                .toList();
    }

    public CustomerResponse update(Long id, CustomerUpdateRequest request){
        Customer customer = customerRepository.findById(id)
                .orElseThrow(()-> new NotFoundException("Customer not found with id " + id));

        validateDuplicatesForUpdate(id, request.documentNumber(),request.email());
        customerMapper.updateCustomerFromRequest(request,customer);

        Customer updateCustomer = customerRepository.save(customer);
        return customerMapper.toResponse(updateCustomer);
    }

    public CustomerResponse patch(Long id, CustomerPatchRequest request) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Customer not found with id " + id));

        if (request.email() != null && request.email().isBlank()) {
            throw new BusinessException("The email address cannot be blank");
        }

        if(request.email() != null && !request.email().equals(customer.getEmail())){
            if(customerRepository.existsByEmailAndIdNot(request.email(),id)){
                throw new BusinessException("The email address already registered by another customer");
            }
        }
        customerMapper.patchCustomerFromRequest(request,customer);

        Customer updatedCustomer = customerRepository.save(customer);
        return customerMapper.toResponse(updatedCustomer);

    }

    public CustomerResponse updateStatus(Long id, CustomerStatusUpdateRequest request) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Customer not found with id " + id));

        customer.setStatus(request.status());

        Customer updatedCustomer = customerRepository.save(customer);
        return customerMapper.toResponse(updatedCustomer);
    }

    private void validateDuplicates(String documentNumber, String email){
        List<String> errors = new ArrayList<>();
        if(customerRepository.existsByDocumentNumber(documentNumber)){
            errors.add("Document number already exists");
        }
        if(customerRepository.existsByEmail(email)){
            errors.add("Email already exists");
        }
        if(!errors.isEmpty()){
            throw new BusinessException(errors);
        }
    }

    private void validateDuplicatesForUpdate(Long id, String documentNumber, String email){
        customerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Customer not found with id " + id));

        List<String> errors = new ArrayList<>();

        if(customerRepository.existsByDocumentNumberAndIdNot(documentNumber,id)){
            errors.add("The document number is already registered by another customer");
        }
        if(customerRepository.existsByEmailAndIdNot(email,id)){
            errors.add("The email adress is already registered y another customer");
        }
        if(!errors.isEmpty()){
            throw new BusinessException(errors);
        }

    }

}
