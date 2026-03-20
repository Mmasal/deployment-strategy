package com.tp.product_service.dto;

import lombok.Data;

@Data
public class ProductRequest {
    private String name;
    private Double price;
    private Boolean available;
}
