package org.example.ss15.service;

import lombok.RequiredArgsConstructor;
import org.example.ss15.entity.*;
import org.example.ss15.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public Review addReview(String email, Long productId,
                            Integer rating, String comment) {

        User user = userRepository.findByEmail(email).orElseThrow();
        Product product = productRepository.findById(productId).orElseThrow();

        // kiểm tra user đã mua sản phẩm chưa
        boolean hasBought = orderRepository.findByUser(user)
                .stream()
                .flatMap(o -> o.getItems().stream())
                .anyMatch(i -> i.getProduct().getId().equals(productId));

        if (!hasBought) {
            throw new RuntimeException("You must buy product before reviewing");
        }

        Review review = new Review();

        review.setUser(user);
        review.setProduct(product);
        review.setRating(rating);
        review.setComment(comment);
        review.setCreatedDate(LocalDateTime.now());

        return reviewRepository.save(review);
    }

    public List<Review> getProductReviews(Long productId) {

        Product product = productRepository.findById(productId)
                .orElseThrow();

        return reviewRepository.findByProduct(product);
    }

}
