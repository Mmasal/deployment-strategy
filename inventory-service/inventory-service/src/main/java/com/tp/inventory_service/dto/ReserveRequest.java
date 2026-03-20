package com.tp.inventory_service.dto;

import lombok.Data;

@Data
public class ReserveRequest {
    private Long productId;
    private Integer quantity;

}
