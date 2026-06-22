package com.textileco.order_service.service;

import com.textileco.order_service.dto.OrderRequest;
import com.textileco.order_service.dto.OrderResponse;
import com.textileco.order_service.entity.Order;
import com.textileco.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderResponse createOrder(OrderRequest request) {

        Order order = Order.builder()
                .productId(request.getProductId())
                .customerName(request.getCustomerName())
                .quantity(request.getQuantity())
                .orderDate(LocalDateTime.now())
                .build();

        Order savedOrder = orderRepository.save(order);

        return mapToResponse(savedOrder);
    }

    public OrderResponse getOrderById(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        return mapToResponse(order);
    }

    public List<OrderResponse> getAllOrders() {

        return orderRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public OrderResponse updateOrder(Long id, OrderRequest request) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setProductId(request.getProductId());
        order.setCustomerName(request.getCustomerName());
        order.setQuantity(request.getQuantity());

        Order updatedOrder = orderRepository.save(order);

        return mapToResponse(updatedOrder);
    }

    public void deleteOrder(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        orderRepository.delete(order);
    }

    private OrderResponse mapToResponse(Order order) {

        return OrderResponse.builder()
                .id(order.getId())
                .productId(order.getProductId())
                .customerName(order.getCustomerName())
                .quantity(order.getQuantity())
                .orderDate(order.getOrderDate())
                .build();
    }
}