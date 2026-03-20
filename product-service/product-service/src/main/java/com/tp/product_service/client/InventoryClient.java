package com.tp.product_service.client;


import com.tp.product_service.dto.ApiResponseDto;
import com.tp.product_service.dto.ReserveRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "inventory-service")
public interface InventoryClient {
    @GetMapping("/inventory/{productId}")
    ResponseEntity<ApiResponseDto> getStock(@PathVariable Long productId);

//    @PostMapping("/inventory/reserve")
//    ResponseEntity<ApiResponseDto> reserveStock(@RequestBody ReserveRequest reserveRequest);
//
//    @PostMapping("/inventory/cancel-reservation")
//    ResponseEntity<ApiResponseDto> cancelReservation(@RequestBody CancelReservationRequest request);


}
