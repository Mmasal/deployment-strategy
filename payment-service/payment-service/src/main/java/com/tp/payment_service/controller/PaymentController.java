package com.tp.payment_service.controller;


import com.tp.payment_service.dto.ApiResponseDto;
import com.tp.payment_service.dto.PaymentRequest;
import com.tp.payment_service.entity.Payment;
import com.tp.payment_service.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<ApiResponseDto> processPayment(@RequestBody PaymentRequest request) {

        Payment response = paymentService.processPayment(request);

        return new ResponseEntity<>(
                new ApiResponseDto("200", "Payment Processed", response),
                HttpStatus.OK
        );
    }
    @GetMapping("/{orderId}")
    public ResponseEntity<String> getPaymentStatus(@PathVariable Long orderId) {
        String status = paymentService.getPaymentStatusByOrderId(orderId);
        return ResponseEntity.ok(status);
    }
}
