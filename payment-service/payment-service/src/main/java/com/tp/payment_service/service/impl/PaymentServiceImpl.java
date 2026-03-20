package com.tp.payment_service.service.impl;

import com.tp.payment_service.client.InventoryClient;
import com.tp.payment_service.client.OrderClient;
import com.tp.payment_service.dto.CancelReservationRequest;
import com.tp.payment_service.dto.PaymentRequest;
import com.tp.payment_service.entity.Payment;
import com.tp.payment_service.entity.PaymentStatus;
import com.tp.payment_service.repository.PaymentRepository;
import com.tp.payment_service.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderClient orderClient;
    private final InventoryClient inventoryClient;

    @Override
    public Payment processPayment(PaymentRequest request) {

        Payment payment = new Payment();
        payment.setOrderId(request.getOrderId());
        payment.setAmount(request.getAmount());
        payment.setStatus(PaymentStatus.PENDING);

        paymentRepository.save(payment);

        // --------------- Random Payment Simulation (90% success) -----------------
        boolean isSuccess = new Random().nextInt(100) < 90;

        if (isSuccess) {
            payment.setStatus(PaymentStatus.SUCCESS);
            paymentRepository.save(payment);

            // Notify Order Service (confirm order)
            orderClient.confirmOrder(request.getOrderId());

            return payment;
        }

        // --------------- If payment fails ----------------
        payment.setStatus(PaymentStatus.FAILED);
        paymentRepository.save(payment);

        // 1. Cancel the order
        orderClient.cancelOrder(request.getOrderId());

        // 2. Rollback the stock (unreserve)
        inventoryClient.cancelReservation(
                new CancelReservationRequest(
                        request.getOrderId(),   // You may change to productId if needed
                        1                       // quantity → you can send actual quantity
                )
        );

        return payment;
    }
    @Override
    public String getPaymentStatusByOrderId(Long orderId) {

        List<Payment> payments = paymentRepository.findByOrderId(orderId);

        if (payments.isEmpty()) {
            return "NO_PAYMENT_FOUND";
        }

        // Usually an order has 1 payment — take the first
        return payments.get(0).getStatus().name();

    }


}

