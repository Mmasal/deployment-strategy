package com.tp.payment_service.client;

import com.tp.payment_service.dto.CancelReservationRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "inventory-service")
public interface InventoryClient {

    @PostMapping("/inventory/cancel-reservation")
    void cancelReservation(CancelReservationRequest request);
}
