package com.tp.order_service.dto;

import com.tp.order_service.entity.OrderStatus;
import lombok.Data;

@Data
public class OrderResponse {
    private Long id;
    private Long productId;
    private Integer quantity;
    private OrderStatus status;
}
