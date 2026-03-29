package com.mirjalol.onlineshop.mapper;

import com.mirjalol.onlineshop.dto.request.ProductRequest;
import com.mirjalol.onlineshop.dto.response.ProductResponse;
import com.mirjalol.onlineshop.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "id", ignore = true)
    Product toEntity(ProductRequest request);

    ProductResponse toResponse(Product product);

    @Mapping(target = "id", ignore = true)
    void updateEntity(ProductRequest request, @MappingTarget Product product);
}