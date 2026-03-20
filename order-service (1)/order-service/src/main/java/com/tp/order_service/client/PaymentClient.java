package com.tp.order_service.client;



import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "payment-service")
public interface PaymentClient {

    @PostMapping("/payment/pay")
    void makePayment(@RequestParam Long orderId, @RequestParam Integer amount);
}
