package com.tp.payment_service.client;

import com.tp.payment_service.dto.OrderUpdateResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "order-service")
public interface OrderClient {

    @PutMapping("/orders/{orderId}/confirm")
    OrderUpdateResponse confirmOrder(@PathVariable Long orderId);

    @PutMapping("/orders/{orderId}/cancel")
    OrderUpdateResponse cancelOrder(@PathVariable Long orderId);
}
