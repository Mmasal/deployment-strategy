package com.tp.order_service.dto;

import com.tp.order_service.entity.OrderStatus;
import lombok.Data;
@Data
public class CancelReservationRequest {
    private Long productId;
    private Integer quantity;
}
