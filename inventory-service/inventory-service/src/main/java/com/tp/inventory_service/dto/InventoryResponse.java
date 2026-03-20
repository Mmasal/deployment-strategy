package com.tp.inventory_service.dto;

import lombok.Data;

@Data
public class InventoryResponse {
    private Long productId;
    private Integer stock;
    private Integer reserved;
}
