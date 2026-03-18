package org.example.ss15.repository;

import org.example.ss15.entity.Order;
import org.example.ss15.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUser(User user);

}
