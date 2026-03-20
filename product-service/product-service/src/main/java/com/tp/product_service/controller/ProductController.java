package com.tp.product_service.controller;

import com.tp.product_service.constants.AppConstants;
import com.tp.product_service.dto.ApiResponseDto;
import com.tp.product_service.dto.ProductRequest;
import com.tp.product_service.dto.ProductResponse;
import com.tp.product_service.entity.Product;
import com.tp.product_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/create")
    public ResponseEntity<ApiResponseDto> createProduct(@RequestBody ProductRequest productRequest) {
productService.createProduct(productRequest);
        return new ResponseEntity<>(new ApiResponseDto(AppConstants.STATUS_201, AppConstants.MESSAGE_201, null), HttpStatus.CREATED);
    }

    //    @GetMapping("/fetchAll")
//    public ResponseEntity<List<ProductResponse>> getAllProducts() {
//        return ResponseEntity.ok(productService.getAllProducts());
//    }
    @GetMapping("/fetchAll")
    public ResponseEntity<ApiResponseDto> getAllProducts() {
        List<ProductResponse> products = productService.getAllProducts();
        return new ResponseEntity<>(new ApiResponseDto(AppConstants.STATUS_201, AppConstants.MESSAGE_200, products), HttpStatus.OK);

    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }
}


