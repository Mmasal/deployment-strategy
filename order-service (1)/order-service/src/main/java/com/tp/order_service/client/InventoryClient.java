package com.tp.order_service.client;

import com.tp.order_service.dto.ApiResponseDto;
import com.tp.order_service.dto.CancelReservationRequest;
import com.tp.order_service.dto.ReserveRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "inventory-service")
public interface InventoryClient {

    @PostMapping("/reserve")
     ResponseEntity<ApiResponseDto> reserveStock(@RequestBody ReserveRequest reserveRequest);

    @PostMapping("/cancel-reservation")
     ResponseEntity<ApiResponseDto> cancelReservation(@RequestBody CancelReservationRequest request);

}
