package com.thomas.creditsystem.product.application;
import com.thomas.creditsystem.product.api.request.ProductCreateRequest;
import com.thomas.creditsystem.product.api.request.ProductPatchRequest;
import com.thomas.creditsystem.product.api.request.ProductUpdateRequest;
import com.thomas.creditsystem.product.api.response.ProductResponse;
import com.thomas.creditsystem.product.domain.Product;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    Product toDomain(ProductCreateRequest request);

    ProductResponse toResponse(Product product);


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    void updateProductFromRequest(ProductUpdateRequest request, @MappingTarget Product product);

    // IGNORA los nulos. Si mandas solo el 'name' en el Patch, solo actualiza el 'name'.
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    void patchProductFromRequest(ProductPatchRequest request, @MappingTarget Product product);
}