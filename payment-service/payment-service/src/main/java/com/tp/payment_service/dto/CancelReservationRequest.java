package com.tp.payment_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CancelReservationRequest {
    private Long productId;
    private Integer quantity;
}
