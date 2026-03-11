package se.edugrade._5_java_enterprice_assignment_2_individual.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.edugrade._5_java_enterprice_assignment_2_individual.dto.ReviewRequest;
import se.edugrade._5_java_enterprice_assignment_2_individual.dto.ReviewResponse;
import se.edugrade._5_java_enterprice_assignment_2_individual.service.ReviewService;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ReviewController {
    private final ReviewService reviewService;

    @PostMapping("/movies/{movieId}/reviews")
    public ResponseEntity<ReviewResponse> addReview(@PathVariable Long movieId,
                                    @RequestBody ReviewRequest reviewRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(reviewService.addReview(movieId, reviewRequest));
    }

    @GetMapping("/movies/{movieId}/reviews")
    public ResponseEntity<List<ReviewResponse>> getReviews(@PathVariable Long movieId){
        return ResponseEntity.ok(reviewService.getReviewsByMovie(movieId));
    }

    @DeleteMapping("/reviews/{reviewId}")
    public ResponseEntity<Void> deleteReview(@PathVariable Long reviewId) {
        reviewService.deleteReview(reviewId);
        return ResponseEntity.noContent().build();
    }
}
