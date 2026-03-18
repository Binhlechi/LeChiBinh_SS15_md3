package org.example.ss15.controller;

import lombok.RequiredArgsConstructor;
import org.example.ss15.entity.Review;
import org.example.ss15.service.ReviewService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class ReviewController {

    private final ReviewService reviewService;

    // CUSTOMER đánh giá
    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping("/reviews")
    public Review addReview(Authentication authentication,
                            @RequestParam Long productId,
                            @RequestParam Integer rating,
                            @RequestParam String comment) {

        String email = authentication.getName();

        return reviewService.addReview(email, productId, rating, comment);
    }

    // xem review của product
    @GetMapping("/products/{id}/reviews")
    public List<Review> getReviews(@PathVariable Long id) {

        return reviewService.getProductReviews(id);
    }

}
