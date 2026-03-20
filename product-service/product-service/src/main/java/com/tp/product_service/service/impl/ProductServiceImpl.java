package com.tp.product_service.service.impl;


import com.tp.product_service.dto.ProductRequest;
import com.tp.product_service.dto.ProductResponse;
import com.tp.product_service.entity.Product;
import com.tp.product_service.exception.ProductNotFoundException;
import com.tp.product_service.mapper.ProductMapper;
import com.tp.product_service.repository.ProductRepository;
import com.tp.product_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    // private final InventoryClient inventoryClient;
//
//    @Override
//    public List<ProductResponse> getAllProducts() {
//        return productRepository.findAll()
//                .stream()
//                .map(productMapper::toDto)
//                .toList();
//    }


    @Override
    public List<ProductResponse> getAllProducts() {
        List<Product> products = productRepository.findAll();
        return products.stream().map(product->productMapper.toDto(product)).toList();
    }

    @Override
    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));

        return productMapper.toDto(product);
    }

    @Override
    public void createProduct(ProductRequest request) {
//        Product product = new Product();
//        product.setAvailable(request.isAvailable());
//        product.setName(request.getName());
//        product.setPrice(request.getPrice());
        System.out.println("REQUEST RECEIVED = " + request);
        Product product = productMapper.toEntity(request);
        productRepository.save(product);


//        if (request.getPrice() < 0)
//            throw new IllegalArgumentException("Price cannot be negative");

        // Feign call to Inventory Service
        //Integer stock = inventoryClient.getStock(request.getName());

        // boolean available = stock != null && stock > 0;

//        Product product = productMapper.toEntity(request);
//        //product.setAvailable(true);//avilable
//      //  System.out.println(product.getName());
//        System.out.println(request);
//
//        Product saved = productRepository.save(product);

        // return productMapper.toDto(saved);
    }
}
