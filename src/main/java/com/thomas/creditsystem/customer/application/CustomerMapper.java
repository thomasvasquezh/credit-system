package com.thomas.creditsystem.customer.application;

import com.thomas.creditsystem.customer.api.request.CustomerCreateRequest;
import com.thomas.creditsystem.customer.api.request.CustomerPatchRequest;
import com.thomas.creditsystem.customer.api.request.CustomerUpdateRequest;
import com.thomas.creditsystem.customer.api.response.CustomerResponse;
import com.thomas.creditsystem.customer.domain.Customer;
import com.thomas.creditsystem.product.api.request.ProductCreateRequest;
import com.thomas.creditsystem.product.api.request.ProductPatchRequest;
import com.thomas.creditsystem.product.api.request.ProductUpdateRequest;
import com.thomas.creditsystem.product.api.response.ProductResponse;
import com.thomas.creditsystem.product.domain.Product;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    Customer toDomain(CustomerCreateRequest request);

    CustomerResponse toResponse(Customer customer);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    void updateCustomerFromRequest(CustomerUpdateRequest request, @MappingTarget Customer customer);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    void patchCustomerFromRequest(CustomerPatchRequest request, @MappingTarget Customer customer);

}
