package com.tp.inventory_service.controller;

import com.tp.inventory_service.constants.AppConstants;
import com.tp.inventory_service.dto.*;
import com.tp.inventory_service.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {
    private final InventoryService inventoryService;

    @GetMapping("/{productId}")
    public ResponseEntity<ApiResponseDto> getStock(@PathVariable Long productId) {
        InventoryResponse inventoryResponse = inventoryService.getStock(productId);

        return new ResponseEntity<>(new ApiResponseDto(AppConstants.STATUS_201, AppConstants.STOCK_AVAILABLE, inventoryResponse), HttpStatus.OK);
    }

    @PostMapping("/reserve")
    public ResponseEntity<ApiResponseDto> reserveStock(@RequestBody ReserveRequest reserveRequest) {
        inventoryService.reserveStock(reserveRequest);

        return new ResponseEntity<>(new ApiResponseDto(AppConstants.STATUS_201, AppConstants.RESERVE, null), HttpStatus.OK);
    }

    @PostMapping("/cancel-reservation")
    public ResponseEntity<ApiResponseDto> cancelReservation(@RequestBody CancelReservationRequest request) {

        inventoryService.cancelReservation(request);

        return new ResponseEntity<>(
                new ApiResponseDto(AppConstants.STATUS_201, AppConstants.CANCLE_RESERVE, null),
                HttpStatus.OK
        );
    }
    @PostMapping("/add")
    public ResponseEntity<ApiResponseDto> addInventory(@RequestBody CreateInventoryRequest request) {

        inventoryService.addInventory(request);

        return new ResponseEntity<>(
                new ApiResponseDto(
                        AppConstants.STATUS_201,
                        AppConstants.INVENTORY_ADDED,
                        null
                ),
                HttpStatus.CREATED
        );
    }

}
