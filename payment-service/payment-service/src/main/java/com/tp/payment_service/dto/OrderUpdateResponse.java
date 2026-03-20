package com.tp.payment_service.dto;


import lombok.Data;

@Data
public class OrderUpdateResponse {

    private Long orderId;
    private String status;
}
