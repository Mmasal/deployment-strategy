package com.tp.product_service.mapper;


import com.tp.product_service.dto.ProductRequest;
import com.tp.product_service.dto.ProductResponse;
import com.tp.product_service.entity.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {


    Product toEntity(ProductRequest request);

    ProductResponse toDto(Product product);
}
