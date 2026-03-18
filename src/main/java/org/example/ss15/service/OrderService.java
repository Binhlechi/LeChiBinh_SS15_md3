package org.example.ss15.service;

import lombok.RequiredArgsConstructor;
import org.example.ss15.dto.OrderItemRequest;
import org.example.ss15.dto.OrderRequest;
import org.example.ss15.entity.*;
import org.example.ss15.repository.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public Order createOrder(String email, OrderRequest request) {

        User user = userRepository.findByEmail(email).orElseThrow();

        Order order = new Order();
        order.setUser(user);
        order.setCreatedDate(LocalDateTime.now());
        order.setStatus("PENDING");

        List<OrderItem> items = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (OrderItemRequest itemReq : request.getItems()) {

            Product product = productRepository
                    .findById(itemReq.getProductId())
                    .orElseThrow();

            OrderItem item = new OrderItem();

            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(itemReq.getQuantity());
            item.setPriceBuy(product.getPrice());

            total = total.add(
                    product.getPrice()
                            .multiply(BigDecimal.valueOf(itemReq.getQuantity()))
            );

            items.add(item);
        }

        order.setTotalMoney(total);
        order.setItems(items);

        return orderRepository.save(order);
    }

    public List<Order> getMyOrders(String email) {

        User user = userRepository.findByEmail(email).orElseThrow();

        return orderRepository.findByUser(user);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order updateStatus(Long id, String status) {

        Order order = orderRepository.findById(id)
                .orElseThrow();

        order.setStatus(status);

        return orderRepository.save(order);
    }
}
