package com.tp.order_service.controller;

import com.tp.order_service.constants.AppConstants;
import com.tp.order_service.dto.ApiResponseDto;
import com.tp.order_service.dto.OrderRequest;
import com.tp.order_service.dto.OrderResponse;
import com.tp.order_service.service.OrderService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/create")
    public ResponseEntity<ApiResponseDto> createOrder(@RequestBody OrderRequest request) {

        OrderResponse response = orderService.createOrder(request);

        return new ResponseEntity<>(new ApiResponseDto(AppConstants.STATUS_200,
                AppConstants.MESSAGE_201, response), HttpStatus.CREATED);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<ApiResponseDto> getOrder(@PathVariable Long orderId) {

        OrderResponse response = orderService.getOrder(orderId);

        return new ResponseEntity<>(
                new ApiResponseDto(AppConstants.STATUS_200,
                        AppConstants.MESSAGE_205, response), HttpStatus.OK);
    }

    @PutMapping("/{orderId}/cancel")
    public ResponseEntity<ApiResponseDto> cancelOrder(@PathVariable Long orderId) {

        OrderResponse response = orderService.cancelOrder(orderId);

        return new ResponseEntity<>(
                new ApiResponseDto(AppConstants.STATUS_200,
                        "Order Cancelled Successfully", response), HttpStatus.OK);
    }
    @PutMapping("/{orderId}/confirm")
    public ResponseEntity<ApiResponseDto> confirmOrder(@PathVariable Long orderId) {

        OrderResponse response = orderService.confirmOrder(orderId);

        return new ResponseEntity<>(
                new ApiResponseDto(
                        AppConstants.STATUS_200,
                        "Order Confirmed Successfully",
                        response
                ),
                HttpStatus.OK
        );
    }

}
