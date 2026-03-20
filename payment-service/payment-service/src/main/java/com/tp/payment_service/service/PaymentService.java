package com.tp.payment_service.service;

import com.tp.payment_service.dto.PaymentRequest;
import com.tp.payment_service.entity.Payment;


import java.util.List;

public interface PaymentService {
    Payment processPayment(PaymentRequest request);
    String getPaymentStatusByOrderId(Long orderId);
}
