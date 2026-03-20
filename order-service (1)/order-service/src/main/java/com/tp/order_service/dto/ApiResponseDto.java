package com.tp.order_service.dto;

import com.tp.order_service.entity.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApiResponseDto {
    private String statusCode;
    private String message;
    private Object data;
}
