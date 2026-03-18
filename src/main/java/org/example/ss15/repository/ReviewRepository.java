package org.example.ss15.repository;

import org.example.ss15.entity.Product;
import org.example.ss15.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByProduct(Product product);

}
