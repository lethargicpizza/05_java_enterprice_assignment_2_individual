package se.edugrade._5_java_enterprice_assignment_2_individual.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se.edugrade._5_java_enterprice_assignment_2_individual.dto.ReviewRequest;
import se.edugrade._5_java_enterprice_assignment_2_individual.dto.ReviewResponse;
import se.edugrade._5_java_enterprice_assignment_2_individual.exception.MovieNotFoundException;
import se.edugrade._5_java_enterprice_assignment_2_individual.exception.ReviewNotFoundException;
import se.edugrade._5_java_enterprice_assignment_2_individual.model.Movie;
import se.edugrade._5_java_enterprice_assignment_2_individual.model.Review;
import se.edugrade._5_java_enterprice_assignment_2_individual.repository.MovieRepository;
import se.edugrade._5_java_enterprice_assignment_2_individual.repository.ReviewRepository;

import java.time.LocalDateTime;
import java.util.List;

import static se.edugrade._5_java_enterprice_assignment_2_individual.service.UtilityService.toReviewResponse;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private static final Logger log = LoggerFactory.getLogger(ReviewService.class);
    private final ReviewRepository reviewRepository;
    private final MovieRepository movieRepository;

    // CRUD-metoder!
    @Transactional
    public ReviewResponse addReview(Long movieId, ReviewRequest reviewRequest) {
        Movie movie = movieRepository.findById(movieId).orElseThrow(() -> {
            log.warn("Movie with id={} not found", movieId);
            return new ReviewNotFoundException(movieId);
        });
        Review review = new Review(
                null,
                reviewRequest.getRating(),
                reviewRequest.getComment(),
                reviewRequest.getReviewer(),
                LocalDateTime.now(),
                movie
        );
        Review saved = reviewRepository.save(review);
        log.info("Added review to movie id={}, rating={}",movieId, reviewRequest.getRating());
        return toReviewResponse(saved);
    }

    public List<ReviewResponse> getReviewsByMovie(Long movieId) {
        if (!movieRepository.existsById(movieId)) {
            log.warn("Movie with id={} not found", movieId);
            throw new MovieNotFoundException(movieId);
        }
        return reviewRepository.findByMovieId(movieId).stream()
                .map(this::toReviewResponse).toList();
    }

    @Transactional
    public void deleteReview(Long reviewId) {
        if (!reviewRepository.existsById(reviewId)) {
            log.warn("Review with id={} not found", reviewId);
            throw new ReviewNotFoundException(reviewId);
        }
        reviewRepository.deleteById(reviewId);
        log.info("Deleted review id={}", reviewId);
    }


    // Hjälp-metoder!
    private ReviewResponse toReviewResponse(Review review) {
        return new ReviewResponse(
                review.getId(),
                review.getRating(),
                review.getComment(),
                review.getReviewer(),
                review.getCreated_date(),
                review.getMovie().getId()
        );
    }
}
