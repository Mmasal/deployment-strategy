package com.tp.order_service.service;



import com.tp.order_service.dto.OrderRequest;
import com.tp.order_service.dto.OrderResponse;

public interface OrderService {

    OrderResponse createOrder(OrderRequest request);

    OrderResponse getOrder(Long orderId);

    OrderResponse cancelOrder(Long orderId);

    OrderResponse confirmOrder(Long orderId);
}

