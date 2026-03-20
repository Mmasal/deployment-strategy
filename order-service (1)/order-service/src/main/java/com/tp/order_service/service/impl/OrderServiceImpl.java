package com.tp.order_service.service.impl;



import com.tp.order_service.client.ProductClient;
import com.tp.order_service.dto.OrderRequest;
import com.tp.order_service.dto.OrderResponse;
import com.tp.order_service.dto.ProductResponse;
import com.tp.order_service.entity.Order;
import com.tp.order_service.entity.OrderStatus;
import com.tp.order_service.exception.OrderNotFoundException;
import com.tp.order_service.mapper.OrderMapper;
import com.tp.order_service.repository.OrderRepository;
import com.tp.order_service.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final ProductClient productClient;
    private final OrderMapper mapper;

    @Override
    public OrderResponse createOrder(OrderRequest request) {

        // Call Product Service
        ProductResponse product = productClient.getProductById(request.getProductId());

        // Create order entity
        Order order = new Order();
        order.setProductId(product.getId());
        order.setQuantity(request.getQuantity());
        order.setStatus(OrderStatus.PENDING);

        // Save
        Order savedOrder = orderRepository.save(order);

        return mapper.toDto(savedOrder);

    }

    @Override
    public OrderResponse getOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with id: " + orderId));


        return mapper.toDto(order);
    }

    @Override
    public OrderResponse cancelOrder(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with id:" + orderId));
        order.setStatus(OrderStatus.CANCELLED);
        Order updated = orderRepository.save(order);

        return mapper.toDto(updated);
    }

    @Override
    public OrderResponse confirmOrder(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with id:" + orderId));

        order.setStatus(OrderStatus.CONFIRMED);

        Order updatedOrder = orderRepository.save(order);

        return mapper.toDto(updatedOrder);
    }

}
