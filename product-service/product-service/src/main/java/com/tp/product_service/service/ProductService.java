package com.tp.product_service.service;

import com.tp.product_service.dto.ProductRequest;
import com.tp.product_service.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    List<ProductResponse> getAllProducts();

    ProductResponse getProductById(Long id);

    void createProduct(ProductRequest productRequest);
}
