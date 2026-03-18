package org.example.ss15.controller;

import lombok.RequiredArgsConstructor;
import org.example.ss15.dto.OrderRequest;
import org.example.ss15.entity.Order;
import org.example.ss15.service.OrderService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // CUSTOMER đặt hàng
    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping
    public Order createOrder(Authentication authentication,
                             @RequestBody OrderRequest request) {

        String email = authentication.getName();

        return orderService.createOrder(email, request);
    }

    // CUSTOMER xem đơn của mình
    @PreAuthorize("hasRole('CUSTOMER')")
    @GetMapping("/my")
    public List<Order> myOrders(Authentication authentication) {

        String email = authentication.getName();

        return orderService.getMyOrders(email);
    }

    // STAFF / ADMIN xem tất cả đơn
    @PreAuthorize("hasAnyRole('STAFF','ADMIN')")
    @GetMapping
    public List<Order> allOrders() {

        return orderService.getAllOrders();
    }

    // STAFF cập nhật trạng thái
    @PreAuthorize("hasRole('STAFF')")
    @PutMapping("/{id}/status")
    public Order updateStatus(@PathVariable Long id,
                              @RequestParam String status) {

        return orderService.updateStatus(id, status);
    }
}
