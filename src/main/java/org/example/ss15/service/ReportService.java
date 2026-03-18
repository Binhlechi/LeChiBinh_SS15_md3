package org.example.ss15.service;

import lombok.RequiredArgsConstructor;
import org.example.ss15.entity.Order;
import org.example.ss15.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final OrderRepository orderRepository;

    public BigDecimal revenueReport() {

        List<Order> orders = orderRepository.findAll();

        return orders.stream()
                .map(Order::getTotalMoney)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

}
