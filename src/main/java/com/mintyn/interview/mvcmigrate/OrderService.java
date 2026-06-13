package com.mintyn.interview.mvcmigrate;

import com.mintyn.interview.mvcmigrate.data.CreateOrderRequest;
import com.mintyn.interview.mvcmigrate.data.PaymentResponse;
import com.mintyn.interview.mvcmigrate.exceptions.OrderNotFoundException;
import com.mintyn.interview.mvcmigrate.exceptions.PaymentFailedException;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by jnwanya on
 * Sat, 13 Jun, 2026
 */
@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final PaymentClient paymentClient;

    public OrderService(OrderRepository orderRepository, PaymentClient paymentClient) {
        this.orderRepository = orderRepository;
        this.paymentClient = paymentClient;
    }

    public List<OrderEntity> getOrdersByCustomer(String customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    public OrderEntity getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order not found: " + id));
    }

    public OrderEntity createOrder(CreateOrderRequest request) {
        PaymentResponse paymentResponse = paymentClient.charge(request.getCustomerId(), request.getAmount());
        if (!paymentResponse.isSuccess()) {
            throw new PaymentFailedException("Payment failed for customer: " + request.getCustomerId());
        }
        OrderEntity order = new OrderEntity();
        order.setCustomerId(request.getCustomerId());
        order.setAmount(request.getAmount());
        order.setStatus("PAID");
        return orderRepository.save(order);
    }
}
